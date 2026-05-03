import { http } from "./http";
import type { CreateOrUpdatePollPayload, Poll, PollResult } from "./types";

export async function getAdminPolls(): Promise<Poll[]> {
  const { data } = await http.get<Poll[]>("/api/admin/polls");
  return data;
}

export async function getPoll(id: number): Promise<Poll> {
  const { data } = await http.get<Poll>(`/api/polls/${id}`);
  return data;
}

export async function createPoll(payload: CreateOrUpdatePollPayload): Promise<Poll> {
  const { data } = await http.post<Poll>("/api/admin/polls", payload);
  return data;
}

export async function updatePoll(id: number, payload: CreateOrUpdatePollPayload): Promise<Poll> {
  const { data } = await http.put<Poll>(`/api/admin/polls/${id}`, payload);
  return data;
}

export async function startPoll(id: number): Promise<Poll> {
  const { data } = await http.post<Poll>(`/api/admin/polls/${id}/start`);
  return data;
}

export async function finishPoll(id: number): Promise<Poll> {
  const { data } = await http.post<Poll>(`/api/admin/polls/${id}/finish`);
  return data;
}

export async function archivePoll(id: number): Promise<Poll> {
  const { data } = await http.post<Poll>(`/api/admin/polls/${id}/archive`);
  return data;
}

export async function getPollResults(id: number): Promise<PollResult> {
  const { data } = await http.get<PollResult>(`/api/admin/polls/${id}/results`);
  return data;
}
