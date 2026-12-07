import sbt._

object LibDependencies {
  // we depend on http-verbs just to integrate via the AuditHooks
  // http calls are made with the underlying play-ws
  val httpVerbsVersion = "15.8.0"

  val common = Seq(
    "org.scalatest"          %% "scalatest"               % "3.2.20"       % Test,
    "com.vladsch.flexmark"   %  "flexmark-all"            % "0.64.8"       % Test,
    "org.scalatestplus"      %% "scalacheck-1-19"         % "3.2.20.0"     % Test,
    "org.scalatestplus"      %% "mockito-5-12"            % "3.2.19.0"     % Test
  )

  val play30 = Seq(
    "uk.gov.hmrc"            %% "http-verbs-play-30"  % httpVerbsVersion,
    "org.wiremock"           %  "wiremock-standalone" % "3.13.2"       % Test,
    "org.slf4j"              %  "slf4j-simple"        % "2.0.20"        % Test
  )
}
