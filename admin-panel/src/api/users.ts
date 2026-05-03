import { http } from "./http";
import type { AdminUser } from "./types";

export async function getAdminUsers(): Promise<AdminUser[]> {
  const { data } = await http.get<AdminUser[]>("/api/admin/users");
  return data;
}

export async function blockUser(id: number): Promise<AdminUser> {
  const { data } = await http.post<AdminUser>(`/api/admin/users/${id}/block`);
  return data;
}

export async function unblockUser(id: number): Promise<AdminUser> {
  const { data } = await http.post<AdminUser>(`/api/admin/users/${id}/unblock`);
  return data;
}
