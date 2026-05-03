import { Card, Typography } from "antd";

export function LogsPage() {
  return (
    <div className="page-stack">
      <div>
        <Typography.Title level={2}>Logs</Typography.Title>
        <Typography.Paragraph type="secondary">
          This section is reserved for the post-MVP admin action log.
        </Typography.Paragraph>
      </div>

      <Card className="panel-card">
        <Typography.Paragraph>
          Planned next: `admin_logs` on the backend and a searchable audit table in the admin
          panel.
        </Typography.Paragraph>
      </Card>
    </div>
  );
}
