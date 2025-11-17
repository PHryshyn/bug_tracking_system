<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<html>
<head>
    <title>Track bug</title>
    <script src="<c:url value='/bootstrap/js/jquery-3.7.1.min.js'/>"></script>
    <link rel="stylesheet" href="<c:url value='/bootstrap/css/bootstrap.css'/>" />
    <script src="<c:url value='/bootstrap/js/bootstrap.js'/>"></script>
</head>
<body>


<div class="container">

<div id="message"></div>

 <spring:url value="/track/bugs/submit" var="submitBugUrl" />
<form:form id="bugForm" modelAttribute="bugCreateDTO" action="<c:url value='/track/bugs/submit'/>" class="row g-3">
    <div class="col-12">
        <form:label path="title" class="form-label">Title: </form:label>
        <div id="title-error" class="error"></div>
        <form:input type="text" path="title" class="form-control"/>
    </div>
    <div class="col-12">
        <form:label path="description">Description: </form:label>
        <div id="description-error" class="error"></div>
        <form:textarea type="text" path="description" class="form-control" rows="3"/>
    </div>

    <div class="col-md-4">
        <form:select path="severity">
            <form:options items="${severities}"/>
        </form:select>
        <div id="severity-error" class="error"></div>
    </div>
    <div class="col-12">
        <input type="submit" value="submit" class="btn btn-primary"/>
    </div>
</form:form>

</div>

<div class="container">

<div class="col-12">
    <h3>Tracked bugs</h3>
    <button id="refreshList" class="btn btn-secondary">Refresh</button>
</div>
<div class="col-12 mt-3">
    <label>Filter by Severity:</label>
        <select id="filterSeverity" class="form-select" style="width: 200px;">
            <option value="">All</option>
            <c:forEach items="${severities}" var="severity">
                <option value="${severity.name}">${severity.name}</option>
            </c:forEach>
        </select>
</div>
<table class="table" id="bugTable">
    <thead>
        <tr>
            <th scope="col">#</th>
            <th scope="col">Title</th>
            <th scope="col">Description</th>
            <th scope="col">Severity</th>
            <th scope="col">Status</th>
            <th scope="col">Created At</th>
            <th scope="col">Last Update</th>
        </tr>
    </thead>
    <tbody></tbody>
</table>

</div>

<script>
  const ctx = "<c:url value='/'/>".replace(/\/$/, "");

  $(document).ready(function() {

    function loadTrackedBugs() {
      $.ajax({
        url: ctx + "/track/bugs",
        method: "GET",
        dataType: "json",
        success: function(data) {
          let tbody = $("#bugTable tbody");
          tbody.empty();

          $.each(data, function(i, bug) {
            tbody.append(
                "<tr data-severity='" + bug.severity + "'>" +
                "<td>" + bug.id + "</td>" +
                "<td>" + bug.title + "</td>" +
                "<td>" + bug.description + "</td>" +
                "<td>" + bug.severity + "</td>" +
                "<td>" + bug.status + "</td>" +
                "<td>" + bug.createdAt + "</td>" +
                "<td>" + bug.updatedAt + "</td>" +
                "</tr>"
            );
          });
        }
      });
    }

    $("#bugForm").on("submit", function(e) {
      e.preventDefault();

      $.ajax({
        url: ctx + "/track/bugs/submit",
        type: "POST",
        data: $(this).serialize(),
        dataType: "json",
        success: function(response) {
          $("#message").html("<b>" + response.message + "</b>");
          $("#bugForm")[0].reset();
          loadTrackedBugs();
          $(".error").text("");
        },
        error: function(xhr, status, error) {
          let errors = xhr.responseJSON;

          $(".error").text(""); // очистить старые

          if (errors.title) {
            $("#title-error").text(errors.title);
          }
          if (errors.description) {
            $("#description-error").text(errors.description);
          }
          if (errors.severity) {
            $("#severity-error").text(errors.severity);
          }
        }
      });
    });

    $("#refreshList").click(function() {
      loadTrackedBugs();
    });


    $("#filterSeverity").on("change", function () {
      let selected = $(this).val();

      $("#bugTable tbody tr").each(function () {
        let rowSeverity = $(this).data("severity");

        if (selected === "" || rowSeverity === selected) {
          $(this).show();
        } else {
          $(this).hide();
        }
      });
    });

    loadTrackedBugs();
  });
</script>

</body>
</html>
