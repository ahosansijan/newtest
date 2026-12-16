package com.theinternet.utils;

import com.theinternet.models.Env;
import com.theinternet.models.EnvData;
import lombok.experimental.UtilityClass;

/**
 * Reads the current environment name from env.json (overridable with -Denv=...)
 * and its config from environment/&lt;env&gt;.json. The config is read once and cached.
 */
@UtilityClass
public class EnvDataReader {
    private final String ENV_FILE = "env.json";
    private final String ENVIRONMENT_FILE_TEMPLATE = "environment/%s.json";
    private final String ENV_PROPERTY = "env";

    private EnvData envData;

    public synchronized EnvData getEnvData() {
        if (envData == null) {
            envData = JsonUtils.deserializeJson(ENVIRONMENT_FILE_TEMPLATE.formatted(getCurrentEnvironment()), EnvData.class);
        }
        return envData;
    }

    private String getCurrentEnvironment() {
        return System.getProperty(ENV_PROPERTY, JsonUtils.deserializeJson(ENV_FILE, Env.class).getEnv());
    }
}
