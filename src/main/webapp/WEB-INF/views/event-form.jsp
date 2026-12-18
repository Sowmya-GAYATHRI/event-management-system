<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>
        <c:choose>
            <c:when test="${event.id > 0}">Edit event</c:when>
            <c:otherwise>New event</c:otherwise>
        </c:choose>
        · Gather
    </title>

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

        </div>

    </aside>


    <!-- Main Content -->
    <main class="main">

        <header class="topbar">

            <div class="breadcrumb">

                <a href="${pageContext.request.contextPath}/admin/events">
                    Events
                </a>

                <span>/</span>

                <c:choose>
                    <c:when test="${event.id > 0}">
                        Edit event
                    </c:when>

                    <c:otherwise>
                        New event
                    </c:otherwise>
                </c:choose>

            </div>

        </header>


        <section class="content form-content">

            <!-- Back Link -->
            <a class="back-link"
               href="${pageContext.request.contextPath}/admin/events">

                ← Back to events

            </a>


            <!-- Page Heading -->
            <div class="page-heading">

                <div>

                    <p class="eyebrow">EVENT DETAILS</p>

                    <h1>
                        <c:choose>
                            <c:when test="${event.id > 0}">
                                Edit event
                            </c:when>

                            <c:otherwise>
                                Create an event
                            </c:otherwise>
                        </c:choose>
                    </h1>

                    <p class="muted">
                        Add the details people need to know.
                    </p>

                </div>

            </div>


            <!-- Error Message -->
            <c:if test="${not empty error}">

                <div class="alert error">

                    <c:out value="${error}"/>

                </div>

            </c:if>


            <!-- Event Form -->
            <form class="form-card"
                  method="post"
                  action="${pageContext.request.contextPath}/admin/events/save">


                <!-- Hidden Fields -->
                <input type="hidden"
                       name="_csrf"
                       value="<c:out value='${csrf}'/>">

                <input type="hidden"
                       name="id"
                       value="<c:out value='${event.id}'/>">


                <!-- Basic Information -->
                <div class="form-section">

                    <div>

                        <h2>Basic information</h2>

                        <p>
                            Give your event a clear name and description.
                        </p>

                    </div>


                    <div class="fields">


                        <!-- Event Name -->
                        <label class="span-2">

                            Event name

                            <input type="text"
                                   name="title"
                                   maxlength="180"
                                   required
                                   placeholder="e.g. Design systems in practice"
                                   value="<c:out value='${event.title}'/>">

                        </label>


                        <!-- Event Type -->
                        <label>

                            Event type

                            <select name="category">

                                <option value="Seminar"
                                    <c:if test="${event.category == 'Seminar'}">
                                        selected
                                    </c:if>>
                                    Seminar
                                </option>

                                <option value="Workshop"
                                    <c:if test="${event.category == 'Workshop'}">
                                        selected
                                    </c:if>>
                                    Workshop
                                </option>

                                <option value="Technical Program"
                                    <c:if test="${event.category == 'Technical Program'}">
                                        selected
                                    </c:if>>
                                    Technical Program
                                </option>

                                <option value="Conference"
                                    <c:if test="${event.category == 'Conference'}">
                                        selected
                                    </c:if>>
                                    Conference
                                </option>

                                <option value="Other"
                                    <c:if test="${event.category == 'Other'}">
                                        selected
                                    </c:if>>
                                    Other
                                </option>

                            </select>

                        </label>


                        <!-- Status -->
                        <label>

                            Status

                            <select name="status">

                                <option value="Upcoming"
                                    <c:if test="${event.status == 'Upcoming'}">
                                        selected
                                    </c:if>>
                                    Upcoming
                                </option>

                                <option value="Ongoing"
                                    <c:if test="${event.status == 'Ongoing'}">
                                        selected
                                    </c:if>>
                                    Ongoing
                                </option>

                                <option value="Completed"
                                    <c:if test="${event.status == 'Completed'}">
                                        selected
                                    </c:if>>
                                    Completed
                                </option>

                                <option value="Cancelled"
                                    <c:if test="${event.status == 'Cancelled'}">
                                        selected
                                    </c:if>>
                                    Cancelled
                                </option>

                            </select>

                        </label>


                        <!-- Description -->
                        <label class="span-2">

                            Description

                            <textarea name="description"
                                      rows="4"
                                      required
                                      placeholder="What will attendees learn or experience?"><c:out value="${event.description}"/></textarea>

                        </label>


                    </div>

                </div>


                <!-- Schedule and Location -->
                <div class="form-section">

                    <div>

                        <h2>Schedule &amp; location</h2>

                        <p>
                            When and where will it take place?
                        </p>

                    </div>


                    <div class="fields">


                        <!-- Venue -->
                        <label class="span-2">

                            Venue

                            <input type="text"
                                   name="venue"
                                   maxlength="220"
                                   required
                                   placeholder="e.g. Innovation Hall, Building A"
                                   value="<c:out value='${event.venue}'/>">

                        </label>


                        <!-- Start Date -->
                        <label>

                            Starts

                            <input type="datetime-local"
                                   name="startAt"
                                   required
                                   value="<c:if test='${event.startAt != null}'><c:out value='${event.startAt.toString().substring(0,16)}'/></c:if>">

                        </label>


                        <!-- End Date -->
                        <label>

                            Ends

                            <input type="datetime-local"
                                   name="endAt"
                                   required
                                   value="<c:if test='${event.endAt != null}'><c:out value='${event.endAt.toString().substring(0,16)}'/></c:if>">

                        </label>


                        <!-- Capacity -->
                        <label>

                            Capacity

                            <input type="number"
                                   name="capacity"
                                   min="0"
                                   required
                                   value="<c:out value='${event.capacity}'/>"
                                   placeholder="0">

                            <small>
                                Set to 0 for no stated limit.
                            </small>

                        </label>


                    </div>

                </div>


                <!-- Form Actions -->
                <div class="form-actions">

                    <a class="button outline"
                       href="${pageContext.request.contextPath}/admin/events">

                        Cancel

                    </a>


                    <button class="button primary" type="submit">

                        Save event <span>→</span>

                    </button>

                </div>


            </form>

        </section>

    </main>

</div>

</body>
</html>
