import { http } from "./http";
import type { AuthResponse, CurrentUser } from "./types";

export async function loginAdmin(email: string, password: string): Promise<AuthResponse> {
  const { data } = await http.post<AuthResponse>("/api/auth/login", { email, password });
  return data;
}

export async function refreshAdminSession(refreshToken: string): Promise<AuthResponse> {
  const { data } = await http.post<AuthResponse>("/api/auth/refresh", { refreshToken });
  return data;
}

export async function logoutAdmin(refreshToken: string): Promise<void> {
  await http.post("/api/auth/logout", { refreshToken });
}

export async function getCurrentUser(): Promise<CurrentUser> {
  const { data } = await http.get<CurrentUser>("/api/auth/me");
  return data;
}
