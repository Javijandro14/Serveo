<%@page import="Models.User"%>
<%@page import="Models.Role"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
    <head>
        <%@include file="../../templates/navbar.jsp" %>
        <title>Users</title>
    </head>
    <body class="min-h-screen bg-slate-100 text-slate-800">
        <%
            List<User> lstUser = (List<User>) request.getAttribute("lstUser");
            List<Role> lstRole = (List<Role>) request.getAttribute("lstRole");
        %>
        <main class="mx-auto max-w-7xl px-6 py-8">

            <!-- Title + Create -->
            <div class="mb-5 flex flex-wrap items-center justify-between gap-3">
                <div>
                    <h1 class="text-2xl font-bold">Users</h1>
                    <p class="text-sm text-slate-500">Manage user accounts and roles</p>
                </div>
                <button id="btnCreate" type="button" class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-semibold text-white shadow hover:bg-blue-700 transition-colors">+ Create User </button>
            </div>

            <!-- Table card -->
            <div class="rounded-xl bg-white shadow">

                <!-- Search + page size -->
                <div class="flex flex-wrap items-center justify-between gap-3 border-b border-slate-200 p-4">
                    <div class="relative w-full sm:w-80">
                        <span class="pointer-events-none absolute left-3 top-2.5 text-slate-400"></span>
                        <input id="searchInput" type="search" placeholder="Search users..." class="w-full rounded-lg border border-slate-300 py-2 pl-10 pr-3 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                    </div>
                    <label class="flex items-center gap-2 text-sm text-slate-600"> Rows per page
                        <select id="pageSize" class="rounded-lg border border-slate-300 px-2 py-1.5 text-sm">
                            <option value="5">5</option>
                            <option value="10" selected>10</option>
                            <option value="25">25</option>
                        </select>
                    </label>
                </div>

                <div class="overflow-x-auto">
                    <table class="min-w-full text-left text-sm">
                        <thead class="bg-slate-50 text-xs uppercase tracking-wide text-slate-500">
                            <tr>
                                <th class="px-4 py-3">Id User</th>
                                <th class="px-4 py-3">Username</th>
                                <th class="px-4 py-3">Role Name</th>
                                <th class="px-4 py-3">Email</th>
                                <th class="px-4 py-3">Phone</th>
                                <th class="px-4 py-3">Password</th>
                                <th class="px-4 py-3">Create Date</th>
                                <th class="px-4 py-3">Mod Date</th>
                                <th class="px-4 py-3 text-right">Actions</th>
                            </tr>
                        </thead>

                        <tbody id="userBody" class="divide-y divide-slate-100">
                            <% for (User u : lstUser) {%>
                            <tr id="user-<%=u.getIdUser()%>">
                                <th scope="row" class="px-4 py-3"> <%=u.getIdUser()%> </th>
                                <td class="px-4 py-3"> <%=u.getName()%> </td>
                                <td class="px-4 py-3"> <%=u.getRole()%> </td>
                                <td class="px-4 py-3"> <%=u.getEmail()%> </td>
                                <td class="px-4 py-3"> <%=u.getPhone()%> </td>
                                <td class="px-4 py-3"> <%=u.getPassword()%> </td>
                                <td class="px-4 py-3"> <%=u.getModDate()%> </td>
                                <td class="px-4 py-3"> <%=u.getCreateDate()%> </td>
                                <td class="whitespace-nowrap px-4 py-3 text-right">
                                    <button type="button" onclick="showView(<%=u.getIdUser()%>)" class="rounded-md bg-slate-100 px-3 py-1 text-xs font-semibold text-slate-700 hover:bg-slate-200">View</button>
                                    <button type="button" onclick="showEdit(<%=u.getIdUser()%>)" class="rounded-md bg-blue-100 px-3 py-1 text-xs font-semibold text-blue-700 hover:bg-blue-200">Edit</button>
                                    <button type="button" onclick="showDelete(<%=u.getIdUser()%>)" class="rounded-md bg-red-100 px-3 py-1 text-xs font-semibold text-red-700 hover:bg-red-200">Delete</button>
                                </td>
                            </tr>
                            <%}%>
                        </tbody>
                    </table>
                </div>

                <!-- Pagination -->
                <div class="flex flex-wrap items-center justify-between gap-3 border-t border-slate-200 p-4">
                    <p id="pageInfo" class="text-sm text-slate-500"></p>
                    <div id="pager" class="flex flex-wrap items-center gap-1"></div>
                </div>
            </div>
        </main>

        <!-- ============ VIEW MODAL ============ -->
        <div id="viewModal" class="modal fixed inset-0 z-50 hidden items-center justify-center bg-black/50 p-4">
            <div class="w-full max-w-lg rounded-2xl bg-white p-6 shadow-xl">
                <div class="mb-4 flex items-center justify-between">
                    <h3 class="text-lg font-bold">User Details</h3>
                    <button type="button" class="js-close text-2xl leading-none text-slate-400 hover:text-slate-600">&times;</button>
                </div>
                <dl class="grid grid-cols-3 gap-y-3 text-sm">
                    <dt class="font-semibold text-slate-500">Id User</dt>   <dd id="vId" class="col-span-2"></dd>
                    <dt class="font-semibold text-slate-500">Username</dt>  <dd id="vUsername" class="col-span-2"></dd>
                    <dt class="font-semibold text-slate-500">Role Name</dt> <dd id="vRole" class="col-span-2"></dd>
                    <dt class="font-semibold text-slate-500">Email</dt>     <dd id="vEmail" class="col-span-2 break-all"></dd>
                    <dt class="font-semibold text-slate-500">Phone</dt>     <dd id="vPhone" class="col-span-2"></dd>
                    <dt class="font-semibold text-slate-500">Password</dt> <dd class="col-span-2 flex items-center gap-2"><span id="vPassword" class="break-all"></span></dd>
                    <dt class="font-semibold text-slate-500">Create Date</dt><dd id="vCreated" class="col-span-2"></dd>
                    <dt class="font-semibold text-slate-500">Mod Date</dt>   <dd id="vModified" class="col-span-2"></dd>
                </dl>
                <div class="mt-6 flex justify-end gap-2">
                    <button id="vDelete" type="button" class="rounded-lg bg-red-600 px-4 py-2 text-sm font-semibold text-white hover:bg-red-700">Delete</button>
                    <button id="vEdit" type="button" class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-semibold text-white hover:bg-blue-700">Edit</button>
                    <button type="button" class="js-close rounded-lg border border-slate-300 px-4 py-2 text-sm font-semibold hover:bg-slate-50">Close</button>
                </div>
            </div>
        </div>

        <!-- ============ CREATE MODAL ============ -->
        <div id="createModal" class="modal fixed inset-0 z-50 hidden items-center justify-center bg-black/50 p-4">
            <form method="post" action="ITSupport" class="w-full max-w-lg rounded-2xl bg-white p-6 shadow-xl">
                <input type="hidden" name="action" value="create">
                <input type="hidden" name="item" value="user">

                <div class="mb-4 flex items-center justify-between">
                    <h3 id="fTitle" class="text-lg font-bold">Create User</h3>
                    <button type="button" class="js-close text-2xl leading-none text-slate-400 hover:text-slate-600">&times;</button>
                </div>

                <div class="grid grid-cols-1 gap-4 sm:grid-cols-2">
                    <div>
                        <label for="cUsername" class="mb-1 block text-sm font-semibold">Username *</label>
                        <input id="cUsername" name="username" type="text" required maxlength="50"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                    </div>
                    <div>
                        <label for="cRole" class="mb-1 block text-sm font-semibold">Role *</label>
                        <select id="cRole" name="role" required
                                class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                                <% for (Role r : lstRole) {%>
                                <option value="<%= r.getIdRole()%>"><%= r.getName()%></option>
                                <%}%>
                        </select>
                    </div>
                    <div class="sm:col-span-2">
                        <label for="cEmail" class="mb-1 block text-sm font-semibold">Email *</label>
                        <input id="cEmail" name="email" type="email" required maxlength="100"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                    </div>
                    <div>
                        <label for="cPhone" class="mb-1 block text-sm font-semibold">Phone</label>
                        <input id="cPhone" name="phone" type="tel" maxlength="30"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                    </div>
                    <div>
                        <label for="cPassword" class="mb-1 block text-sm font-semibold">Password <span id="pwReq">*</span></label>
                        <input id="cPassword" name="password" type="password" maxlength="100" autocomplete="new-password"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                        <p id="pwHint" class="mt-1 hidden text-xs text-slate-500">Leave blank to keep the current password.</p>
                    </div>
                </div>

                <div class="mt-6 flex justify-end gap-2">
                    <button type="button" class="js-close rounded-lg border border-slate-300 px-4 py-2 text-sm font-semibold hover:bg-slate-50">Cancel</button>
                    <button id="cSubmit" type="submit" class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-semibold text-white hover:bg-blue-700">Create</button>
                </div>
            </form>
        </div>
        <!-- ============ EDIT MODAL ============ -->
        <div id="editModal" class="modal fixed inset-0 z-50 hidden items-center justify-center bg-black/50 p-4">
            <form method="post" action="ITSupport" class="w-full max-w-lg rounded-2xl bg-white p-6 shadow-xl">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="item" value="user">
                <input type="hidden" name="id" id="eId">

                <div class="mb-4 flex items-center justify-between">
                    <h3 id="fTitle" class="text-lg font-bold">Edit User</h3>
                    <button type="button" class="js-close text-2xl leading-none text-slate-400 hover:text-slate-600">&times;</button>
                </div>

                <div class="grid grid-cols-1 gap-4 sm:grid-cols-2">
                    <div>
                        <label for="eUsername" class="mb-1 block text-sm font-semibold">Username *</label>
                        <input id="eUsername" name="username" type="text" required maxlength="50"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                    </div>
                    <div>
                        <label for="eRole" class="mb-1 block text-sm font-semibold">Role *</label>
                        <select id="eRole" name="role" required
                                class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                                <% for (Role r : lstRole) {%>
                                <option value="<%= r.getIdRole()%>"><%= r.getName()%></option>
                                <%}%>
                        </select>
                    </div>
                    <div class="sm:col-span-2">
                        <label for="eEmail" class="mb-1 block text-sm font-semibold">Email *</label>
                        <input id="eEmail" name="email" type="email" required maxlength="100"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                    </div>
                    <div>
                        <label for="ePhone" class="mb-1 block text-sm font-semibold">Phone</label>
                        <input id="ePhone" name="phone" type="tel" maxlength="30"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                    </div>
                    <div>
                        <label for="ePassword" class="mb-1 block text-sm font-semibold">Password <span id="pwReq">*</span></label>
                        <input id="ePassword" name="password" type="password" maxlength="100" autocomplete="new-password"
                               class="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500">
                        <p id="pwHint" class="mt-1 hidden text-xs text-slate-500">Leave blank to keep the current password.</p>
                    </div>
                </div>

                <div class="mt-6 flex justify-end gap-2">
                    <button type="button" class="js-close rounded-lg border border-slate-300 px-4 py-2 text-sm font-semibold hover:bg-slate-50">Cancel</button>
                    <button id="eSubmit" type="submit" class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-semibold text-white hover:bg-blue-700">Edit</button>
                </div>
            </form>
        </div>

        <!-- ============ DELETE CONFIRM MODAL ============ -->
        <div id="deleteModal" class="modal fixed inset-0 z-50 hidden items-center justify-center bg-black/50 p-4">
            <form method="post" action="ITSupport" class="w-full max-w-lg rounded-2xl bg-white p-6 shadow-xl">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="item" value="user">
                <input type="hidden" name="id" id="dId">
                
                <div class="mb-3 flex h-12 w-12 items-center justify-center rounded-full bg-red-100 text-2xl">⚠️</div>
                <h3 class="text-lg font-bold">Delete user?</h3>
                <p class="mt-2 text-sm text-slate-600">
                    You are about to permanently delete <strong id="dName"></strong>. This action cannot be undone.
                </p>
                <div class="mt-6 flex justify-end gap-2">
                    <button type="button" class="js-close rounded-lg border border-slate-300 px-4 py-2 text-sm font-semibold hover:bg-slate-50">Cancel</button>
                    <button type="submit" class="rounded-lg bg-red-600 px-4 py-2 text-sm font-semibold text-white hover:bg-red-700">Yes, delete</button>
                </div>
            </form>
        </div>

        <script>

            // ---------- helpers ----------
            var $ = function (id) {
                return document.getElementById(id);
            };
            var body = $('userBody');
            var allRows = Array.prototype.slice.call(body.querySelectorAll('tr[data-id]'));
            var filtered = allRows.slice();
            var page = 1;
            var pageSize = parseInt($('pageSize').value, 10);
            var currentRow = null;

            // ---------- modals ----------
            function openModal(id) {
                var m = $(id);
                m.classList.remove('hidden');
                m.classList.add('flex');
            }
            function closeModals() {
                Array.prototype.forEach.call(document.querySelectorAll('.modal'), function (m) {
                    m.classList.add('hidden');
                    m.classList.remove('flex');
                });
            }
            Array.prototype.forEach.call(document.querySelectorAll('.js-close'), function (b) {
                b.addEventListener('click', closeModals);
            });
            Array.prototype.forEach.call(document.querySelectorAll('.modal'), function (m) {
                m.addEventListener('mousedown', function (e) {
                    if (e.target === m)
                        closeModals();
                });
            });
            document.addEventListener('keydown', function (e) {
                if (e.key === 'Escape')
                    closeModals();
            });

            // ---------- view / edit / delete / create ----------
            function showView(row) {
                user = document.querySelector("#user-"+row).querySelectorAll("td");
                $('vUsername').textContent = user[0].innerHTML;
                $('vRole').textContent = user[1].innerHTML;
                $('vEmail').textContent = user[2].innerHTML;
                $('vPhone').textContent = user[3].innerHTML || '-';
                $('vPassword').textContent = user[4].innerHTML;
                $('vCreated').textContent = user[5].innerHTML;
                $('vModified').textContent = user[6].innerHTML;
                closeModals();
                openModal('viewModal');
            }

            function showEdit(row) {
                user = document.querySelector("#user-"+row).querySelectorAll("td");
                $('eId').value = row;
                $('eUsername').value = user[0].innerHTML;
                $('vRole').value = user[1].innerHTML;
                $('eEmail').value = user[2].innerHTML;
                $('ePhone').value = user[3].innerHTML || '-';
                $('ePassword').value = user[4].innerHTML;
                
                
                closeModals();
                openModal('editModal');
                //$('fUsername').focus();
            }

            function showCreate() {
                closeModals();
                openModal('createModal');
                //$('fUsername').focus();
            }

            function showDelete(row) {
                user = document.querySelector("#user-"+row).querySelectorAll("td");
                $('dId').value = row;
                $('dName').textContent = user[0].innerHTML;
                closeModals();
                openModal('deleteModal');
            }

            $('btnCreate').addEventListener('click', showCreate);
            $('vEdit').addEventListener('click', function () {
                if (currentRow)
                    showEdit(currentRow);
            });
            $('vDelete').addEventListener('click', function () {
                if (currentRow)
                    showDelete(currentRow);
            });
            $('togglePw').addEventListener('click', function () {
                pwVisible = !pwVisible;
                setPassword();
            });

            // ---------- search + pagination ----------
            function applyFilter() {
                var q = $('searchInput').value.trim().toLowerCase();
                filtered = allRows.filter(function (r) {
                    if (!q)
                        return true;
                    var d = r.dataset;
                    var hay = [d.id, d.username, d.role, d.email, d.phone, d.created, d.modified].join(' ').toLowerCase();
                    return hay.indexOf(q) !== -1;
                });
                page = 1;
                render();
            }

            function pageButton(label, target, opts) {
                var b = document.createElement('button');
                b.type = 'button';
                b.textContent = label;
                var base = 'rounded-md px-3 py-1.5 text-sm font-medium transition-colors ';
                if (opts.disabled) {
                    b.className = base + 'cursor-not-allowed text-slate-300';
                    b.disabled = true;
                } else if (opts.active) {
                    b.className = base + 'bg-blue-600 text-white';
                } else {
                    b.className = base + 'text-slate-600 hover:bg-slate-100';
                    b.addEventListener('click', function () {
                        page = target;
                        render();
                    });
                }
                return b;
            }

            function renderPager(totalPages) {
                var pager = $('pager');
                pager.innerHTML = '';
                if (totalPages <= 1)
                    return;

                pager.appendChild(pageButton('Prev', page - 1, {disabled: page === 1}));

                var start = Math.max(1, page - 2);
                var end = Math.min(totalPages, start + 4);
                start = Math.max(1, end - 4);

                if (start > 1) {
                    pager.appendChild(pageButton('1', 1, {active: page === 1}));
                    if (start > 2)
                        pager.appendChild(pageButton('…', 0, {disabled: true}));
                }
                for (var i = start; i <= end; i++) {
                    pager.appendChild(pageButton(String(i), i, {active: i === page}));
                }
                if (end < totalPages) {
                    if (end < totalPages - 1)
                        pager.appendChild(pageButton('…', 0, {disabled: true}));
                    pager.appendChild(pageButton(String(totalPages), totalPages, {active: page === totalPages}));
                }

                pager.appendChild(pageButton('Next', page + 1, {disabled: page === totalPages}));
            }

            function render() {
                var total = filtered.length;
                var totalPages = Math.max(1, Math.ceil(total / pageSize));
                if (page > totalPages)
                    page = totalPages;

                var from = (page - 1) * pageSize;
                var to = Math.min(from + pageSize, total);

                allRows.forEach(function (r) {
                    r.classList.add('hidden');
                });
                filtered.slice(from, to).forEach(function (r) {
                    r.classList.remove('hidden');
                });

                $('emptyRow').classList.toggle('hidden', total !== 0);
                $('pageInfo').textContent = total === 0
                        ? 'No results'
                        : 'Showing ' + (from + 1) + '–' + to + ' of ' + total + ' users';

                renderPager(totalPages);
            }

            $('searchInput').addEventListener('input', applyFilter);
            $('pageSize').addEventListener('change', function () {
                pageSize = parseInt(this.value, 10);
                page = 1;
                render();
            });

            render();

            // Auto-hide the flash message
            var flash = $('flash');
            if (flash)
                setTimeout(function () {
                    flash.style.display = 'none';
                }, 4000);

        </script>
    </body>
</html>