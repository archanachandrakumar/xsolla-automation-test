package com.qa.config;

import org.aeonbits.owner.Config;
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "file:${user.dir}/src/test/resources/EnvironmentConfig.properties"})
public interface EnvironmentConfig extends Config {
    @Key("run_local")
    @DefaultValue("true")
    public Boolean run_local();

    @DefaultValue("xsolla")
    public String client();

    @DefaultValue("operating_system")
    public String operating_system();

    @DefaultValue("qa")
    public String env();

    @Key("${client}.${env}.url")
    public String url();

    @Key("${client}.${env}.username")
    public String username();

    @Key("${client}.${env}.password")
    public String password();

}

