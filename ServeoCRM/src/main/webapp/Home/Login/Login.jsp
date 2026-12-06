<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html lang="en">
    <head>
        <%@include file="../../templates/navbar.jsp" %>
        <title>Sign In</title>
    </head>
    <body class="login-bg min-h-screen text-slate-800">
        <main class="min-h-screen flex items-center justify-center p-4">
            <form action="/ServeoCRM/Login" method="POST" class="w-full max-w-sm bg-white rounded-2xl shadow-xl p-8">

                <div class="text-center mb-6">
                    <div class="mx-auto mb-3 flex h-12 w-12 items-center justify-center rounded-full bg-blue-600 text-white text-xl">🔒</div>
                    <h1 class="text-2xl font-bold">Welcome</h1>
                    <p class="text-sm text-slate-500">Sign in to continue</p>
                </div>
                <input type="hidden" name="item" value="access">
                <label for="username" class="block text-sm font-semibold mb-1">Username</label>
                <input type="username" id="username" name="username" required autofocus class="w-full rounded-lg border border-slate-300 px-3 py-2 mb-4 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                <label for="password" class="block text-sm font-semibold mb-1">Password</label>
                <input type="password" id="password" name="password" required class="w-full rounded-lg border border-slate-300 px-3 py-2 mb-6 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">

                <button type="submit" class="w-full rounded-lg bg-blue-600 py-2.5 font-semibold text-white hover:bg-blue-700 active:bg-blue-800 transition-colors">Login</button>
            </form>
        </main>
    </body>
</html>
