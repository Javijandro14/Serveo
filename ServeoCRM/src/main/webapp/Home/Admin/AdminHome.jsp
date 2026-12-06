<!DOCTYPE html>
<html lang="en">
<head>
        <%@include file="/templates/navbar.jsp" %>
  <title>Admin Home</title>
</head>
<body class="min-h-screen bg-slate-100 text-slate-800 flex flex-col">

  <main class="flex flex-1 flex-col items-center justify-center px-6 py-10 text-center">
    <h2 class="text-3xl font-bold">Welcome</h2>
    <p class="mt-1 mb-8 text-slate-500">Administrator dashboard</p>

    <nav class="grid w-full max-w-3xl grid-cols-2 gap-5 sm:grid-cols-3">
      <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
        <span class="mb-2 block text-3xl">?</span>Manage Users
      </a>
      <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
        <span class="mb-2 block text-3xl">?</span>Roles &amp; Permissions
      </a>
      <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
        <span class="mb-2 block text-3xl">?</span>Reports
      </a>
      <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
        <span class="mb-2 block text-3xl">?</span>Audit Logs
      </a>
      <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
        <span class="mb-2 block text-3xl">??</span>System Settings
      </a>
      <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
        <span class="mb-2 block text-3xl">?</span>Customer Accounts
      </a>
    </nav>
  </main>

</body>
</html>
