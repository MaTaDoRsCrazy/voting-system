import { http } from "./http";
import type { AdminDashboard } from "./types";

export async function getDashboard(): Promise<AdminDashboard> {
  const { data } = await http.get<AdminDashboard>("/api/admin/dashboard");
  return data;
}
