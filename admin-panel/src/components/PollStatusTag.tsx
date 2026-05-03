import { Tag } from "antd";
import type { PollStatus, UserStatus } from "../api/types";

const pollColors: Record<PollStatus, string> = {
  DRAFT: "default",
  ACTIVE: "green",
  FINISHED: "blue",
  ARCHIVED: "volcano"
};

const userColors: Record<UserStatus, string> = {
  ACTIVE: "green",
  BLOCKED: "red"
};

export function PollStatusTag({ status }: { status: PollStatus }) {
  return <Tag color={pollColors[status]}>{status}</Tag>;
}

export function UserStatusTag({ status }: { status: UserStatus }) {
  return <Tag color={userColors[status]}>{status}</Tag>;
}
