<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List,com.practice.temples.model.Temple" %>
<%
List<Temple> temples=(List<Temple>)request.getAttribute("temples");
List<String> districts=(List<String>)request.getAttribute("districts");
Temple selected=(Temple)request.getAttribute("selectedTemple");
String ctx=request.getContextPath();
%>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Andhra Pradesh Temple Directory</title><link rel="stylesheet" href="<%=ctx%>/assets/style.css"></head>
<body>
<div class="gov-strip">GOVERNMENT-PORTAL-INSPIRED DEMO <span>INDEPENDENT EDUCATIONAL PROJECT · NOT AN OFFICIAL GOVERNMENT WEBSITE</span></div>
<header class="masthead"><div class="emblem">ॐ</div><div><div class="tiny">SPIRITUAL HERITAGE OF ANDHRA PRADESH</div><h1>Andhra Pradesh Temple Directory</h1><p>Explore sacred places, history and heritage across the state</p></div></header>
<nav><a href="<%=ctx%>/temples">Home</a><a href="#directory">Temple Directory</a><a href="#about">About this portal</a><a href="https://tms.ap.gov.in/" target="_blank" rel="noopener">Official AP Endowments Portal ↗</a></nav>
<main class="wrap">
<section class="hero"><div class="hero-copy"><span class="pill">TEMPLE HERITAGE • HISTORY • LOCATIONS</span><h2>Discover the sacred heritage of Andhra Pradesh</h2>
<p>Explore selected temples, their traditional histories, presiding deities, locations and useful official references.</p></div><div class="hero-symbol">🛕</div></section>
<div class="notice"><strong>Information note:</strong> This is a learning/demo directory, not an official government portal. Historical summaries include traditional accounts and brief public-history notes. Confirm current timings, festivals, travel and services with the temple or official department.</div>
<section class="stats"><div><b>10</b><span>Featured temples</span></div><div><b><%=districts.size()%></b><span>Districts represented</span></div><div><b>01</b><span>State heritage directory</span></div></section>
<section id="directory" class="section-head"><div><span class="tiny green">EXPLORE AND DISCOVER</span><h2>Featured temples</h2><p>Search by temple, deity, district or a word from its history.</p></div><span class="count"><%=temples.size()%> temples shown</span></section>
<form class="searchbar" method="get" action="<%=ctx%>/temples"><input name="q" value="<%=request.getAttribute("query")%>" placeholder="Search temple, deity, district or history...">
<select name="district"><option value="">All districts</option><%for(String d:districts){%><option value="<%=d%>" <%=d.equals(request.getAttribute("selectedDistrict"))?"selected":""%>><%=d%></option><%}%></select>
<button>Search</button><a class="clear" href="<%=ctx%>/temples">Reset</a></form>
<%if(selected!=null){%><section class="detail">
<a class="back" href="<%=ctx%>/temples">← Back to all temples</a><span class="tiny green">TEMPLE PROFILE</span><h2><%=selected.getName()%></h2>
<div class="meta"><span>📍 <%=selected.getLocality()%>, <%=selected.getDistrict()%> District</span><span>🙏 <%=selected.getDeity()%></span><span><%=selected.getCategory()%></span></div>
<h3>Location</h3><p><%=selected.getAddress()%></p><a class="btn" target="_blank" rel="noopener" href="<%=selected.getMapUrl()%>">Open location in Google Maps ↗</a>
<h3>History and tradition</h3><p><%=selected.getHistory()%></p><h3>Religious and cultural significance</h3><p><%=selected.getSignificance()%></p>
<h3>Highlights</h3><ul><%for(String h:selected.getHighlights()){%><li><%=h%></li><%}%></ul>
<h3>References</h3><p>Further information: <a href="<%=selected.getReferenceUrl()%>" target="_blank" rel="noopener"><%=selected.getReferenceTitle()%> ↗</a></p>
</section><%}else{%>
<section class="cards"><%for(Temple t:temples){%><article class="temple-card"><div class="card-top"><span class="temple-icon">🛕</span><span class="district"><%=t.getDistrict()%></span></div>
<div class="tiny green"><%=t.getCategory()%></div><h3><%=t.getName()%></h3><p class="deity">🙏 <%=t.getDeity()%></p><p class="place">📍 <%=t.getLocality()%>, <%=t.getDistrict()%></p>
<p class="summary"><%=t.getSignificance()%></p><div class="card-links"><a href="<%=ctx%>/temples?id=<%=t.getId()%>">View full details →</a><a target="_blank" rel="noopener" href="<%=t.getMapUrl()%>">Map ↗</a></div></article><%}%>
<%if(temples.isEmpty()){%><div class="empty">No temples match your search. Try another name or district.</div><%}%></section><%}%>
<section id="about" class="about"><div><span class="tiny green">ABOUT THE DIRECTORY</span><h2>Preserving spiritual heritage through information</h2><p>This sample portal demonstrates how a Java Servlet and JSP application can present structured temple information. The records are maintained in Java source code and do not require a database.</p></div><div class="official"><h3>Official information and services</h3><p>For authoritative temple information, online services, darshan, seva, accommodation and donations, visit the Andhra Pradesh Endowments Department portal.</p><a href="https://tms.ap.gov.in/" target="_blank" rel="noopener">AP Endowments — Temple Management System ↗</a><p class="source-note">District government references are linked within individual temple profiles wherever available.</p></div></section>
</main><footer>Andhra Pradesh Temple Directory · Java WAR practice project · No database · Not an official government website</footer>
</body></html>
