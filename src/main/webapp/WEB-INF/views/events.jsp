
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Events · Gather</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/app.css">
</head>

<body>

<div class="shell">

    <!-- Sidebar -->
    <aside class="sidebar">

        <a class="brand"
           href="${pageContext.request.contextPath}/admin/events">

            <span class="brand-mark">G</span>
            gather<span class="brand-dot">.</span>

        </a>

        <div class="side-label">WORKSPACE</div>

        <a class="nav-item active"
           href="${pageContext.request.contextPath}/admin/events">

            <span>▦</span> Events

        </a>

        <a class="nav-item"
           href="${pageContext.request.contextPath}/admin/registrations">

            <span>◎</span> Registrations

        </a>

        <div class="side-bottom">

            <div class="avatar">A</div>

            <div class="account">

                <b>Administrator</b>

                <small>
                    <c:out value="${sessionScope.adminEmail}"/>
                </small>

            </div>

            <!-- Logout -->
            <form method="post"
                  action="${pageContext.request.contextPath}/logout">

                <input type="hidden"
                       name="_csrf"
                       value="${csrf}">

                <button class="icon-button" title="Sign out">
                    ↗
                </button>

            </form>

        </div>

    </aside>


    <!-- Main Content -->
    <main class="main">

        <!-- Topbar -->
        <header class="topbar">

            <div class="breadcrumb">
                Workspace <span>/</span> Events
            </div>

            <div class="top-right">
                <span class="live-dot"></span>
                Admin workspace
            </div>

        </header>


        <section class="content">

            <!-- Page Heading -->
            <div class="page-heading">

                <div>

                    <p class="eyebrow">YOUR PROGRAMMING</p>

                    <h1>Events</h1>

                    <p class="muted">
                        Plan, publish, and keep every gathering on track.
                    </p>

                </div>

                <a class="button primary"
                   href="${pageContext.request.contextPath}/admin/events/new">

                    ＋ <span>Create event</span>

                </a>

            </div>


            <!-- Statistics -->
            <div class="stats">


                <!-- Total Events -->
                <div class="stat-card">

                    <div class="stat-icon purple">▦</div>

                    <div>
                        <small>Total events</small>

                        <strong>
                            <c:out value="${counts['Total']}"/>
                        </strong>
                    </div>

                    <span class="stat-note">
                        in your workspace
                    </span>

                </div>


                <!-- Upcoming -->
                <div class="stat-card">

                    <div class="stat-icon green">◷</div>

                    <div>
                        <small>Upcoming</small>

                        <strong>
                            <c:out value="${counts['Upcoming'] == null ? 0 : counts['Upcoming']}"/>
                        </strong>
                    </div>

                    <span class="stat-note">
                        ready to happen
                    </span>

                </div>


                <!-- Completed -->
                <div class="stat-card">

                    <div class="stat-icon blue">◎</div>

                    <div>
                        <small>Completed</small>

                        <strong>
                            <c:out value="${counts['Completed'] == null ? 0 : counts['Completed']}"/>
                        </strong>
                    </div>

                    <span class="stat-note">
                        successfully wrapped
                    </span>

                </div>


                <!-- Ongoing -->
                <div class="stat-card">

                    <div class="stat-icon orange">⌁</div>

                    <div>
                        <small>Ongoing</small>

                        <strong>
                            <c:out value="${counts['Ongoing'] == null ? 0 : counts['Ongoing']}"/>
                        </strong>
                    </div>

                    <span class="stat-note">
                        happening now
                    </span>

                </div>

            </div>


            <!-- Events Section -->
            <div class="section-head">

                <div>

                    <h2>
                        All events

                        <span class="count">
                            <c:out value="${fn:length(events)}"/>
                        </span>

                    </h2>

                    <p class="muted">
                        A complete view of your event calendar.
                    </p>

                </div>

            </div>


            <!-- Search and Filter -->
            <form class="toolbar"
                  method="get"
                  action="${pageContext.request.contextPath}/admin/events">


                <label class="search">

                    <span>⌕</span>

                    <input type="text"
                           name="q"
                           value="${fn:escapeXml(param.q)}"
                           placeholder="Search events or venues…">

                </label>


                <select name="status" aria-label="Filter by status">

                    <option value="All"
                        <c:if test="${empty param.status or param.status == 'All'}">
                            selected
                        </c:if>>
                        All
                    </option>

                    <option value="Upcoming"
                        <c:if test="${param.status == 'Upcoming'}">
                            selected
                        </c:if>>
                        Upcoming
                    </option>

                    <option value="Ongoing"
                        <c:if test="${param.status == 'Ongoing'}">
                            selected
                        </c:if>>
                        Ongoing
                    </option>

                    <option value="Completed"
                        <c:if test="${param.status == 'Completed'}">
                            selected
                        </c:if>>
                        Completed
                    </option>

                    <option value="Cancelled"
                        <c:if test="${param.status == 'Cancelled'}">
                            selected
                        </c:if>>
                        Cancelled
                    </option>

                </select>


                <button class="button outline" type="submit">
                    Filter
                </button>

            </form>


            <!-- Success Messages -->
            <c:if test="${param.message == 'saved'}">

                <div class="alert success">
                    Event saved successfully.
                </div>

            </c:if>


            <c:if test="${param.message == 'deleted'}">

                <div class="alert success">
                    Event deleted.
                </div>

            </c:if>


            <!-- Events Table -->
            <div class="table-wrap">

                <table>

                    <thead>

                        <tr>

                            <th>EVENT</th>
                            <th>DATE &amp; TIME</th>
                            <th>VENUE</th>
                            <th>CAPACITY</th>
                            <th>STATUS</th>
                            <th></th>

                        </tr>

                    </thead>


                    <tbody>

                        <!-- Display Events -->
                        <c:forEach items="${events}" var="e">

                            <tr>


                                <!-- Event Details -->
                                <td>

                                    <div class="event-cell">

                                        <div class="event-symbol">

                                            <c:choose>

                                                <c:when test="${e.category == 'Workshop'}">
                                                    ✳
                                                </c:when>

                                                <c:when test="${e.category == 'Seminar'}">
                                                    ◈
                                                </c:when>

                                                <c:otherwise>
                                                    ⌘
                                                </c:otherwise>

                                            </c:choose>

                                        </div>


                                        <div>

                                            <b>
                                                <c:out value="${e.title}"/>
                                            </b>

                                            <small>
                                                <c:out value="${e.category}"/>
                                            </small>

                                        </div>

                                    </div>

                                </td>


                                <!-- Date and Time -->
                                <td>

                                    <b class="date">

                                        <c:out value="${fn:replace(fn:substring(e.startAt.toString(), 0, 10), '-', '.')}"/>

                                    </b>

                                    <small>

                                        <c:out value="${fn:substring(e.startAt.toString(), 11, 16)}"/>

                                        –

                                        <c:out value="${fn:substring(e.endAt.toString(), 11, 16)}"/>

                                    </small>

                                </td>


                                <!-- Venue -->
                                <td>

                                    <span class="venue">

                                        <c:out value="${e.venue}"/>

                                    </span>

                                </td>


                                <!-- Capacity -->
                                <td>

                                    <span class="capacity">

                                        <c:out value="${e.capacity}"/> seats

                                    </span>

                                </td>


                                <!-- Status -->
                                <td>

                                    <span class="badge ${fn:toLowerCase(e.status)}">

                                        <i></i>

                                        <c:out value="${e.status}"/>

                                    </span>

                                </td>


                                <!-- Actions -->
                                <td>

                                    <div class="row-actions">


                                        <!-- Edit -->
                                        <a href="${pageContext.request.contextPath}/admin/events/${e.id}/edit"
                                           class="icon-button"
                                           title="Edit">

                                            ✎

                                        </a>


                                        <!-- Delete -->
                                        <form method="post"
                                              action="${pageContext.request.contextPath}/admin/events/delete"
                                              onsubmit="return confirm('Delete this event?')">

                                            <input type="hidden"
                                                   name="_csrf"
                                                   value="${csrf}">

                                            <input type="hidden"
                                                   name="id"
                                                   value="${e.id}">

                                            <button class="icon-button danger"
                                                    type="submit"
                                                    title="Delete">

                                                ⌫

                                            </button>

                                        </form>

                                    </div>

                                </td>


                            </tr>

                        </c:forEach>


                        <!-- Empty State -->
                        <c:if test="${empty events}">

                            <tr>

                                <td colspan="6">

                                    <div class="empty">

                                        <div class="empty-icon">
                                            ✳
                                        </div>

                                        <h3>No events found</h3>

                                        <p>
                                            Create an event or adjust your search filters.
                                        </p>

                                        <a class="button primary"
                                           href="${pageContext.request.contextPath}/admin/events/new">

                                            Create your first event

                                        </a>

                                    </div>

                                </td>

                            </tr>

                        </c:if>


                    </tbody>

                </table>

            </div>


            <!-- Table Footer -->
            <footer class="table-foot">

                Showing

                <b>
                    <c:out value="${fn:length(events)}"/>
                </b>

                event

                <c:if test="${fn:length(events) != 1}">
                    s
                </c:if>

            </footer>


        </section>

    </main>

</div>

</body>
</html>

