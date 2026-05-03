import { createContext, useContext, useMemo, useState } from "react";
import type { ReactNode } from "react";
import { ACCESS_TOKEN_KEY, REFRESH_TOKEN_KEY, USER_KEY } from "../api/http";
import type { AuthResponse, CurrentUser } from "../api/types";

interface AuthContextValue {
  accessToken: string | null;
  refreshToken: string | null;
  user: CurrentUser | null;
  signIn: (response: AuthResponse) => void;
  signOut: () => void;
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

function readStoredUser(): CurrentUser | null {
  const raw = window.localStorage.getItem(USER_KEY);
  if (!raw) return null;
  try {
    return JSON.parse(raw) as CurrentUser;
  } catch {
    return null;
  }
}

export function AuthProvider({ children }: { children: ReactNode }) {
  const [accessToken, setAccessToken] = useState<string | null>(
    window.localStorage.getItem(ACCESS_TOKEN_KEY)
  );
  const [refreshToken, setRefreshToken] = useState<string | null>(
    window.localStorage.getItem(REFRESH_TOKEN_KEY)
  );
  const [user, setUser] = useState<CurrentUser | null>(readStoredUser);

  const value = useMemo<AuthContextValue>(
    () => ({
      accessToken,
      refreshToken,
      user,
      signIn: (response) => {
        setAccessToken(response.accessToken);
        setRefreshToken(response.refreshToken);
        setUser(response.user);
        window.localStorage.setItem(ACCESS_TOKEN_KEY, response.accessToken);
        window.localStorage.setItem(REFRESH_TOKEN_KEY, response.refreshToken);
        window.localStorage.setItem(USER_KEY, JSON.stringify(response.user));
      },
      signOut: () => {
        setAccessToken(null);
        setRefreshToken(null);
        setUser(null);
        window.localStorage.removeItem(ACCESS_TOKEN_KEY);
        window.localStorage.removeItem(REFRESH_TOKEN_KEY);
        window.localStorage.removeItem(USER_KEY);
      }
    }),
    [accessToken, refreshToken, user]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error("useAuth must be used inside AuthProvider");
  }
  return context;
}
