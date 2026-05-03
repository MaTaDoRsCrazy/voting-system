import { Navigate, Route, Routes } from "react-router-dom";
import { AdminLayout } from "./layouts/AdminLayout";
import { DashboardPage } from "./pages/DashboardPage";
import { LoginPage } from "./pages/LoginPage";
import { LogsPage } from "./pages/LogsPage";
import { PollCreatePage } from "./pages/PollCreatePage";
import { PollEditPage } from "./pages/PollEditPage";
import { PollResultsPage } from "./pages/PollResultsPage";
import { PollsPage } from "./pages/PollsPage";
import { ProtectedRoute } from "./routes/ProtectedRoute";
import { UsersPage } from "./pages/UsersPage";

export function App() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route
        path="/"
        element={
          <ProtectedRoute>
            <AdminLayout />
          </ProtectedRoute>
        }
      >
        <Route index element={<Navigate to="/dashboard" replace />} />
        <Route path="dashboard" element={<DashboardPage />} />
        <Route path="polls" element={<PollsPage />} />
        <Route path="polls/new" element={<PollCreatePage />} />
        <Route path="polls/:id/edit" element={<PollEditPage />} />
        <Route path="polls/:id/results" element={<PollResultsPage />} />
        <Route path="users" element={<UsersPage />} />
        <Route path="logs" element={<LogsPage />} />
      </Route>
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}
