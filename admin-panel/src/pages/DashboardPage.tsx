import { Card, Col, Row, Skeleton, Statistic, Typography, message } from "antd";
import { useEffect, useState } from "react";
import { getDashboard } from "../api/dashboard";
import type { AdminDashboard } from "../api/types";

export function DashboardPage() {
  const [data, setData] = useState<AdminDashboard | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    void (async () => {
      try {
        setData(await getDashboard());
      } catch (caught) {
        const text = caught instanceof Error ? caught.message : "Unable to load dashboard";
        message.error(text);
      } finally {
        setLoading(false);
      }
    })();
  }, []);

  return (
    <div className="page-stack">
      <div>
        <Typography.Title level={2}>Dashboard</Typography.Title>
        <Typography.Paragraph type="secondary">
          A quick operational snapshot of users, polls, and participation.
        </Typography.Paragraph>
      </div>

      {loading || !data ? (
        <Skeleton active />
      ) : (
        <Row gutter={[16, 16]}>
          <Col xs={24} md={12} xl={6}>
            <Card className="metric-card">
              <Statistic title="Total users" value={data.totalUsers} />
            </Card>
          </Col>
          <Col xs={24} md={12} xl={6}>
            <Card className="metric-card">
              <Statistic title="Active users" value={data.activeUsers} />
            </Card>
          </Col>
          <Col xs={24} md={12} xl={6}>
            <Card className="metric-card">
              <Statistic title="Blocked users" value={data.blockedUsers} />
            </Card>
          </Col>
          <Col xs={24} md={12} xl={6}>
            <Card className="metric-card">
              <Statistic title="Total votes" value={data.totalVotes} />
            </Card>
          </Col>
          <Col xs={24} md={12} xl={8}>
            <Card className="metric-card">
              <Statistic title="Active polls" value={data.activePolls} />
            </Card>
          </Col>
          <Col xs={24} md={12} xl={8}>
            <Card className="metric-card">
              <Statistic title="Finished polls" value={data.finishedPolls} />
            </Card>
          </Col>
          <Col xs={24} md={12} xl={8}>
            <Card className="metric-card">
              <Statistic title="Archived polls" value={data.archivedPolls} />
            </Card>
          </Col>
        </Row>
      )}
    </div>
  );
}
