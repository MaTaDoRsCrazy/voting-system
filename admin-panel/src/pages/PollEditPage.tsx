import { Skeleton, Typography, message } from "antd";
import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { getPoll, updatePoll } from "../api/polls";
import { PollForm } from "../components/PollForm";
import type { CreateOrUpdatePollPayload, Poll } from "../api/types";

export function PollEditPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [poll, setPoll] = useState<Poll | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    void (async () => {
      try {
        setPoll(await getPoll(Number(id)));
      } catch (caught) {
        const text = caught instanceof Error ? caught.message : "Unable to load poll";
        message.error(text);
      } finally {
        setLoading(false);
      }
    })();
  }, [id]);

  return (
    <div className="page-stack">
      <div>
        <Typography.Title level={2}>Edit poll</Typography.Title>
        <Typography.Paragraph type="secondary">
          Only draft polls can be edited before launch.
        </Typography.Paragraph>
      </div>

      {loading || !poll ? (
        <Skeleton active />
      ) : (
        <PollForm
          title={`Edit: ${poll.title}`}
          submitLabel="Save changes"
          initialPoll={poll}
          onSubmit={async (payload: CreateOrUpdatePollPayload) => {
            await updatePoll(Number(id), payload);
            message.success("Poll updated");
            navigate("/polls");
          }}
        />
      )}
    </div>
  );
}
