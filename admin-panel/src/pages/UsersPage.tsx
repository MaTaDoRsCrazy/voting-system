import { Button, Card, Space, Table, Typography, message } from "antd";
import type { ColumnsType } from "antd/es/table";
import { useEffect, useState } from "react";
import { blockUser, getAdminUsers, unblockUser } from "../api/users";
import { UserStatusTag } from "../components/PollStatusTag";
import type { AdminUser } from "../api/types";

export function UsersPage() {
  const [users, setUsers] = useState<AdminUser[]>([]);
  const [loading, setLoading] = useState(true);

  async function loadUsers() {
    setLoading(true);
    try {
      setUsers(await getAdminUsers());
    } catch (caught) {
      const text = caught instanceof Error ? caught.message : "Unable to load users";
      message.error(text);
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    void loadUsers();
  }, []);

  const columns: ColumnsType<AdminUser> = [
    {
      title: "Name",
      dataIndex: "fullName",
      key: "fullName"
    },
    {
      title: "Email",
      dataIndex: "email",
      key: "email"
    },
    {
      title: "Role",
      dataIndex: "role",
      key: "role"
    },
    {
      title: "Status",
      dataIndex: "status",
      key: "status",
      render: (status) => <UserStatusTag status={status} />
    },
    {
      title: "Actions",
      key: "actions",
      render: (_, user) => (
        <Space>
          {user.status === "ACTIVE" ? (
            <Button
              danger
              size="small"
              onClick={async () => {
                await blockUser(user.id);
                message.success("User blocked");
                await loadUsers();
              }}
            >
              Block
            </Button>
          ) : (
            <Button
              size="small"
              onClick={async () => {
                await unblockUser(user.id);
                message.success("User unblocked");
                await loadUsers();
              }}
            >
              Unblock
            </Button>
          )}
        </Space>
      )
    }
  ];

  return (
    <div className="page-stack">
      <div>
        <Typography.Title level={2}>Users</Typography.Title>
        <Typography.Paragraph type="secondary">
          Review registered accounts and moderate access to voting.
        </Typography.Paragraph>
      </div>

      <Card className="panel-card">
        <Table rowKey="id" loading={loading} columns={columns} dataSource={users} pagination={false} />
      </Card>
    </div>
  );
}
