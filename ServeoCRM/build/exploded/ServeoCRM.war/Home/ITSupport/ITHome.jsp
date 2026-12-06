<html lang="en">
    <head>
        <%@include file="/templates/navbar.jsp" %>
        <title>IT Home</title>
    </head>
    <body class="min-h-screen bg-slate-100 text-slate-800 flex flex-col">

        <main class="flex flex-1 flex-col items-center justify-center px-6 py-10 text-center">
            <h2 class="text-3xl font-bold">Welcome</h2>
            <p class="mt-1 mb-8 text-slate-500">IT operations</p>

            <nav class="grid w-full max-w-3xl grid-cols-2 gap-5 sm:grid-cols-3">
                <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
                    <span class="mb-2 block text-3xl">?</span>Support Tickets
                </a>
                <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
                    <span class="mb-2 block text-3xl">?</span>Asset Inventory
                </a>
                <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
                    <span class="mb-2 block text-3xl">??</span>Server Status
                </a>
                <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
                    <span class="mb-2 block text-3xl">?</span>Password Resets
                </a>
                <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
                    <span class="mb-2 block text-3xl">??</span>Security Alerts
                </a>
                <a href="#" class="menu-card rounded-xl bg-white p-6 font-semibold shadow hover:shadow-lg">
                    <span class="mb-2 block text-3xl">?</span>Software Requests
                </a>
            </nav>
        </main>

    </body>
</html>
