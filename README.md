
--Mobile and API Test automation framework case.--

Technologies: java 17, Maven, Appium, Rest-Assured, Junit5

Running Tests:
All Tests: mvn clean install
API only: mvn test "-Dgroups=api"

Config: Browser, environment, timeout can be managed in "config.properties"

Environment data stored in environments.json