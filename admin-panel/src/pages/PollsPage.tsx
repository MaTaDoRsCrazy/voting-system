import { Button, Card, Space, Table, Typography, message } from "antd";
import type { ColumnsType } from "antd/es/table";
import dayjs from "dayjs";
import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { archivePoll, finishPoll, getAdminPolls, startPoll } from "../api/polls";
import { PollStatusTag } from "../components/PollStatusTag";
import type { Poll } from "../api/types";

export function PollsPage() {
  const [polls, setPolls] = useState<Poll[]>([]);
  const [loading, setLoading] = useState(true);

  async function loadPolls() {
    setLoading(true);
    try {
      setPolls(await getAdminPolls());
    } catch (caught) {
      const text = caught instanceof Error ? caught.message : "Unable to load polls";
      message.error(text);
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    void loadPolls();
  }, []);

  const columns: ColumnsType<Poll> = [
    {
      title: "Title",
      dataIndex: "title",
      key: "title",
      render: (_, poll) => (
        <div>
          <Typography.Text strong>{poll.title}</Typography.Text>
          <div className="muted-text">{poll.description ?? "No description"}</div>
        </div>
      )
    },
    {
      title: "Status",
      dataIndex: "status",
      key: "status",
      render: (status) => <PollStatusTag status={status} />
    },
    {
      title: "Type",
      dataIndex: "type",
      key: "type"
    },
    {
      title: "Period",
      key: "period",
      render: (_, poll) =>
        `${dayjs(poll.startsAt).format("DD.MM.YYYY HH:mm")} - ${dayjs(poll.endsAt).format(
          "DD.MM.YYYY HH:mm"
        )}`
    },
    {
      title: "Actions",
      key: "actions",
      render: (_, poll) => (
        <Space wrap>
          <Link to={`/polls/${poll.id}/results`}>Results</Link>
          {poll.status === "DRAFT" ? <Link to={`/polls/${poll.id}/edit`}>Edit</Link> : null}
          {poll.status === "DRAFT" ? (
            <Button
              size="small"
              onClick={async () => {
                await startPoll(poll.id);
                message.success("Poll started");
                await loadPolls();
              }}
            >
              Start
            </Button>
          ) : null}
          {poll.status === "ACTIVE" ? (
            <Button
              size="small"
              onClick={async () => {
                await finishPoll(poll.id);
                message.success("Poll finished");
                await loadPolls();
              }}
            >
              Finish
            </Button>
          ) : null}
          {poll.status !== "ARCHIVED" ? (
            <Button
              size="small"
              danger
              onClick={async () => {
                await archivePoll(poll.id);
                message.success("Poll archived");
                await loadPolls();
              }}
            >
              Archive
            </Button>
          ) : null}
        </Space>
      )
    }
  ];

  return (
    <div className="page-stack">
      <div className="page-header-row">
        <div>
          <Typography.Title level={2}>Polls</Typography.Title>
          <Typography.Paragraph type="secondary">
            Create, launch, and control the full poll lifecycle.
          </Typography.Paragraph>
        </div>
        <Link to="/polls/new">
          <Button type="primary">Create poll</Button>
        </Link>
      </div>

      <Card className="panel-card">
        <Table rowKey="id" loading={loading} columns={columns} dataSource={polls} pagination={false} />
      </Card>
    </div>
  );
}
