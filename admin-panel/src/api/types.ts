export type PollType = "SINGLE_CHOICE" | "MULTIPLE_CHOICE";
export type PollStatus = "DRAFT" | "ACTIVE" | "FINISHED" | "ARCHIVED";
export type UserRole = "USER" | "ADMIN";
export type UserStatus = "ACTIVE" | "BLOCKED";

export interface CurrentUser {
  id: number;
  email: string;
  fullName: string;
  role: UserRole;
  status: UserStatus;
}

export interface AuthResponse {
  accessToken: string;
  refreshToken: string;
  tokenType: string;
  user: CurrentUser;
}

export interface PollOption {
  id: number;
  text: string;
  sortOrder: number;
}

export interface Poll {
  id: number;
  title: string;
  description: string | null;
  type: PollType;
  status: PollStatus;
  isAnonymous: boolean;
  isPublic: boolean;
  showResults: boolean;
  showResultsAfterFinish: boolean;
  startsAt: string;
  endsAt: string;
  options: PollOption[];
  alreadyVoted?: boolean | null;
}

export interface CreateOrUpdatePollPayload {
  title: string;
  description?: string;
  type: PollType;
  isAnonymous: boolean;
  isPublic: boolean;
  showResults: boolean;
  showResultsAfterFinish: boolean;
  startsAt: string;
  endsAt: string;
  options: string[];
}

export interface PollResultOption {
  optionId: number;
  text: string;
  votes: number;
  percent: number;
}

export interface PollResult {
  pollId: number;
  totalVotes: number;
  options: PollResultOption[];
}

export interface AdminDashboard {
  totalUsers: number;
  activeUsers: number;
  blockedUsers: number;
  activePolls: number;
  finishedPolls: number;
  archivedPolls: number;
  totalVotes: number;
}

export interface AdminUser {
  id: number;
  email: string;
  fullName: string;
  role: UserRole;
  status: UserStatus;
}
