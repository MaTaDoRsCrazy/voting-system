import { message, Typography } from "antd";
import { useNavigate } from "react-router-dom";
import { createPoll } from "../api/polls";
import { PollForm } from "../components/PollForm";
import type { CreateOrUpdatePollPayload } from "../api/types";

export function PollCreatePage() {
  const navigate = useNavigate();

  return (
    <div className="page-stack">
      <div>
        <Typography.Title level={2}>Create poll</Typography.Title>
        <Typography.Paragraph type="secondary">
          Draft the poll content, configure visibility, and prepare the voting window.
        </Typography.Paragraph>
      </div>

      <PollForm
        title="New poll"
        submitLabel="Create poll"
        onSubmit={async (payload: CreateOrUpdatePollPayload) => {
          await createPoll(payload);
          message.success("Poll created");
          navigate("/polls");
        }}
      />
    </div>
  );
}
