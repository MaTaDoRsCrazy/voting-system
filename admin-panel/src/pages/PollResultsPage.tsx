import { Card, Col, Progress, Row, Skeleton, Statistic, Typography, message } from "antd";
import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getPoll, getPollResults } from "../api/polls";
import type { Poll, PollResult } from "../api/types";

export function PollResultsPage() {
  const { id } = useParams();
  const [poll, setPoll] = useState<Poll | null>(null);
  const [results, setResults] = useState<PollResult | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    void (async () => {
      try {
        const pollId = Number(id);
        const [pollData, resultsData] = await Promise.all([getPoll(pollId), getPollResults(pollId)]);
        setPoll(pollData);
        setResults(resultsData);
      } catch (caught) {
        const text = caught instanceof Error ? caught.message : "Unable to load results";
        message.error(text);
      } finally {
        setLoading(false);
      }
    })();
  }, [id]);

  return (
    <div className="page-stack">
      <div>
        <Typography.Title level={2}>Poll results</Typography.Title>
        <Typography.Paragraph type="secondary">
          Monitor participation and distribution across answer options.
        </Typography.Paragraph>
      </div>

      {loading || !poll || !results ? (
        <Skeleton active />
      ) : (
        <>
          <Card className="panel-card">
            <Typography.Title level={4}>{poll.title}</Typography.Title>
            <Typography.Paragraph type="secondary">
              {poll.description ?? "No description"}
            </Typography.Paragraph>
          </Card>

          <Row gutter={[16, 16]}>
            <Col xs={24} md={8}>
              <Card className="metric-card">
                <Statistic title="Total votes" value={results.totalVotes} />
              </Card>
            </Col>
            <Col xs={24} md={8}>
              <Card className="metric-card">
                <Statistic title="Options" value={results.options.length} />
              </Card>
            </Col>
            <Col xs={24} md={8}>
              <Card className="metric-card">
                <Statistic title="Status" value={poll.status} />
              </Card>
            </Col>
          </Row>

          <Card className="panel-card">
            <div className="results-list">
              {results.options.map((option) => (
                <div key={option.optionId} className="result-row">
                  <div className="result-head">
                    <Typography.Text strong>{option.text}</Typography.Text>
                    <Typography.Text>{option.votes} votes</Typography.Text>
                  </div>
                  <Progress percent={option.percent} strokeColor="#125b50" />
                </div>
              ))}
            </div>
          </Card>
        </>
      )}
    </div>
  );
}
