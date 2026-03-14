<!DOCTYPE html>
<html>
<head>
    <title>Google Map</title>
    <style>
        #map {
            height: 400px;
            width: 100%;
        }
        .container {
            margin: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h3>Google Maps Location</h3>
        
        <form method="get">
            Enter latitude: <input type="text" name="latitude" value="40.7128"><br>
            Enter longitude: <input type="text" name="longitude" value="-72.3940"><br>
            <input type="submit" value="ShowMap">
        </form>
        
        <div id="map"></div>
    </div>

    <% 
        String latParam = request.getParameter("latitude");
        String lngParam = request.getParameter("longitude");
        
        double lat = 40.7128;
        double lng = -72.3940;
        
        if(latParam != null && !latParam.isEmpty()) {
            lat = Double.parseDouble(latParam);
        }
        if(lngParam != null && !lngParam.isEmpty()) {
            lng = Double.parseDouble(lngParam);
        }
    %>

    <script>
        function initMap() {
            var location = {lat: <%= lat %>, lng: <%= lng %>};
            var map = new google.maps.Map(
                document.getElementById('map'), 
                {zoom: 10, center: location}
            );
            new google.maps.Marker({position: location, map: map});
        }
    </script>

    <!-- Corrected API Key line -->
    <script src="https://maps.googleapis.com/maps/api/js?key=AIzaSyDrWLDmGfyw-f16Hk4dLs0OnRbne8bX2M0&callback=initMap" async defer></script>
</body>
</html>