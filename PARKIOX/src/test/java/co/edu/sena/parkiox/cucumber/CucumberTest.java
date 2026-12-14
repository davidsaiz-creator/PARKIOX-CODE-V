package co.edu.sena.parkiox.cucumber;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("co.edu.sena.parkiox.cucumber")
class CucumberTest {}
