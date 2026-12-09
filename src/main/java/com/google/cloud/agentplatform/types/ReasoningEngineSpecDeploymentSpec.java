/*
 * Copyright 2025 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// Auto-generated code. Do not edit.

package com.google.cloud.agentplatform.types;

import static com.google.common.collect.ImmutableList.toImmutableList;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.auto.value.AutoValue;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.genai.JsonSerializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** The specification of a Reasoning Engine deployment. */
@AutoValue
@JsonDeserialize(builder = ReasoningEngineSpecDeploymentSpec.Builder.class)
public abstract class ReasoningEngineSpecDeploymentSpec extends JsonSerializable {
  /** The agent server mode. */
  @JsonProperty("agentServerMode")
  public abstract Optional<AgentServerMode> agentServerMode();

  /**
   * Optional. Concurrency for each container and agent server. Recommended value: 2 * cpu + 1.
   * Defaults to 9.
   */
  @JsonProperty("containerConcurrency")
  public abstract Optional<Integer> containerConcurrency();

  /**
   * Optional. Environment variables to be set with the Reasoning Engine deployment. The environment
   * variables can be updated through the UpdateReasoningEngine API.
   */
  @JsonProperty("env")
  public abstract Optional<List<EnvVar>> env();

  /**
   * Optional. The maximum number of application instances that can be launched to handle increased
   * traffic. Defaults to 100. Range: [1, 1000]. If VPC-SC or PSC-I is enabled, the acceptable range
   * is [1, 100].
   */
  @JsonProperty("maxInstances")
  public abstract Optional<Integer> maxInstances();

  /**
   * Optional. The minimum number of application instances that will be kept running at all times.
   * Defaults to 1. Range: [0, 75].
   */
  @JsonProperty("minInstances")
  public abstract Optional<Integer> minInstances();

  /** Optional. Configuration for PSC-I. */
  @JsonProperty("pscInterfaceConfig")
  public abstract Optional<PscInterfaceConfig> pscInterfaceConfig();

  /**
   * Optional. Resource limits for each container. Only 'cpu' and 'memory' keys are supported.
   * Defaults to {"cpu": "4", "memory": "4Gi"}. * The only supported values for CPU are '1', '2',
   * '4', '6' and '8'. For more information, go to
   * https://cloud.google.com/run/docs/configuring/cpu. * The only supported values for memory are
   * '1Gi', '2Gi', ... '32 Gi'. * For required cpu on different memory values, go to
   * https://cloud.google.com/run/docs/configuring/memory-limits
   */
  @JsonProperty("resourceLimits")
  public abstract Optional<Map<String, String>> resourceLimits();

  /**
   * Optional. Environment variables where the value is a secret in Secret Manager. Secrets must be
   * global secrets in the same project as the Reasoning Engine. At startup (and during deployment
   * validation for service-account-based deployments), the Reasoning Engine accesses the referenced
   * secrets using its configured runtime identity. Grant the Secret Manager Secret Accessor role
   * (`roles/secretmanager.secretAccessor`) on the specific secret to an isolated per-agent identity
   * (`identity_type = AGENT_IDENTITY`) or a dedicated custom `service_account`. When using
   * `AGENT_IDENTITY`, create the Reasoning Engine first without `secret_env`, grant access to its
   * provisioned agent identity (prepend `principal://` to `effective_identity`), and then update
   * the Reasoning Engine to add `secret_env`. WARNING: Avoid granting secret access to the default
   * Vertex AI Reasoning Engine Service Agent
   * (`service-{project_number}@gcp-sa-aiplatform-re.iam.gserviceaccount.com`), which is shared
   * across all Reasoning Engines in the project that do not specify an isolated identity or custom
   * service account; any principal with permission to deploy or update agents in the project can
   * access secrets granted to it. Also restrict `aiplatform.reasoningEngines.update` permissions on
   * `AGENT_IDENTITY` engines.
   */
  @JsonProperty("secretEnv")
  public abstract Optional<List<SecretEnvVar>> secretEnv();

  /** Optional. Agent Gateway configuration for the Reasoning Engine deployment. */
  @JsonProperty("agentGatewayConfig")
  public abstract Optional<ReasoningEngineSpecDeploymentSpecAgentGatewayConfig>
      agentGatewayConfig();

  /**
   * Optional. Specifies the configuration for keep-alive probe. Contains configuration on a
   * specified endpoint that a deployment host should use to keep the container alive based on the
   * probe settings. Pass an empty message (`{}`) to use the default keep-alive probe (`max_seconds
   * = 3600`), which is supported for `AdkApp` (`agent_framework = "google-adk"`) deployments.
   * Custom `http_get` and `max_seconds` settings are only supported when deploying via
   * `ContainerSpec` or `SourceCodeSpec.ImageSpec`.
   */
  @JsonProperty("keepAliveProbe")
  public abstract Optional<KeepAliveProbe> keepAliveProbe();

  /** Instantiates a builder for ReasoningEngineSpecDeploymentSpec. */
  @ExcludeFromGeneratedCoverageReport
  public static Builder builder() {
    return new AutoValue_ReasoningEngineSpecDeploymentSpec.Builder();
  }

  /** Creates a builder with the same values as this instance. */
  public abstract Builder toBuilder();

  /** Builder for ReasoningEngineSpecDeploymentSpec. */
  @AutoValue.Builder
  public abstract static class Builder {
    /**
     * For internal usage. Please use `ReasoningEngineSpecDeploymentSpec.builder()` for
     * instantiation.
     */
    @JsonCreator
    private static Builder create() {
      return new AutoValue_ReasoningEngineSpecDeploymentSpec.Builder();
    }

    /**
     * Setter for agentServerMode.
     *
     * <p>agentServerMode: The agent server mode.
     */
    @JsonProperty("agentServerMode")
    public abstract Builder agentServerMode(AgentServerMode agentServerMode);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder agentServerMode(Optional<AgentServerMode> agentServerMode);

    /** Clears the value of agentServerMode field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearAgentServerMode() {
      return agentServerMode(Optional.empty());
    }

    /**
     * Setter for agentServerMode given a known enum.
     *
     * <p>agentServerMode: The agent server mode.
     */
    @CanIgnoreReturnValue
    public Builder agentServerMode(AgentServerMode.Known knownType) {
      return agentServerMode(new AgentServerMode(knownType));
    }

    /**
     * Setter for agentServerMode given a string.
     *
     * <p>agentServerMode: The agent server mode.
     */
    @CanIgnoreReturnValue
    public Builder agentServerMode(String agentServerMode) {
      return agentServerMode(new AgentServerMode(agentServerMode));
    }

    /**
     * Setter for containerConcurrency.
     *
     * <p>containerConcurrency: Optional. Concurrency for each container and agent server.
     * Recommended value: 2 * cpu + 1. Defaults to 9.
     */
    @JsonProperty("containerConcurrency")
    public abstract Builder containerConcurrency(Integer containerConcurrency);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder containerConcurrency(Optional<Integer> containerConcurrency);

    /** Clears the value of containerConcurrency field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearContainerConcurrency() {
      return containerConcurrency(Optional.empty());
    }

    /**
     * Setter for env.
     *
     * <p>env: Optional. Environment variables to be set with the Reasoning Engine deployment. The
     * environment variables can be updated through the UpdateReasoningEngine API.
     */
    @JsonProperty("env")
    public abstract Builder env(List<EnvVar> env);

    /**
     * Setter for env.
     *
     * <p>env: Optional. Environment variables to be set with the Reasoning Engine deployment. The
     * environment variables can be updated through the UpdateReasoningEngine API.
     */
    @CanIgnoreReturnValue
    public Builder env(EnvVar... env) {
      return env(Arrays.asList(env));
    }

    /**
     * Setter for env builder.
     *
     * <p>env: Optional. Environment variables to be set with the Reasoning Engine deployment. The
     * environment variables can be updated through the UpdateReasoningEngine API.
     */
    @CanIgnoreReturnValue
    public Builder env(EnvVar.Builder... envBuilders) {
      return env(
          Arrays.asList(envBuilders).stream()
              .map(EnvVar.Builder::build)
              .collect(toImmutableList()));
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder env(Optional<List<EnvVar>> env);

    /** Clears the value of env field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearEnv() {
      return env(Optional.empty());
    }

    /**
     * Setter for maxInstances.
     *
     * <p>maxInstances: Optional. The maximum number of application instances that can be launched
     * to handle increased traffic. Defaults to 100. Range: [1, 1000]. If VPC-SC or PSC-I is
     * enabled, the acceptable range is [1, 100].
     */
    @JsonProperty("maxInstances")
    public abstract Builder maxInstances(Integer maxInstances);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder maxInstances(Optional<Integer> maxInstances);

    /** Clears the value of maxInstances field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearMaxInstances() {
      return maxInstances(Optional.empty());
    }

    /**
     * Setter for minInstances.
     *
     * <p>minInstances: Optional. The minimum number of application instances that will be kept
     * running at all times. Defaults to 1. Range: [0, 75].
     */
    @JsonProperty("minInstances")
    public abstract Builder minInstances(Integer minInstances);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder minInstances(Optional<Integer> minInstances);

    /** Clears the value of minInstances field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearMinInstances() {
      return minInstances(Optional.empty());
    }

    /**
     * Setter for pscInterfaceConfig.
     *
     * <p>pscInterfaceConfig: Optional. Configuration for PSC-I.
     */
    @JsonProperty("pscInterfaceConfig")
    public abstract Builder pscInterfaceConfig(PscInterfaceConfig pscInterfaceConfig);

    /**
     * Setter for pscInterfaceConfig builder.
     *
     * <p>pscInterfaceConfig: Optional. Configuration for PSC-I.
     */
    @CanIgnoreReturnValue
    public Builder pscInterfaceConfig(PscInterfaceConfig.Builder pscInterfaceConfigBuilder) {
      return pscInterfaceConfig(pscInterfaceConfigBuilder.build());
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder pscInterfaceConfig(Optional<PscInterfaceConfig> pscInterfaceConfig);

    /** Clears the value of pscInterfaceConfig field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearPscInterfaceConfig() {
      return pscInterfaceConfig(Optional.empty());
    }

    /**
     * Setter for resourceLimits.
     *
     * <p>resourceLimits: Optional. Resource limits for each container. Only 'cpu' and 'memory' keys
     * are supported. Defaults to {"cpu": "4", "memory": "4Gi"}. * The only supported values for CPU
     * are '1', '2', '4', '6' and '8'. For more information, go to
     * https://cloud.google.com/run/docs/configuring/cpu. * The only supported values for memory are
     * '1Gi', '2Gi', ... '32 Gi'. * For required cpu on different memory values, go to
     * https://cloud.google.com/run/docs/configuring/memory-limits
     */
    @JsonProperty("resourceLimits")
    public abstract Builder resourceLimits(Map<String, String> resourceLimits);

    @ExcludeFromGeneratedCoverageReport
    abstract Builder resourceLimits(Optional<Map<String, String>> resourceLimits);

    /** Clears the value of resourceLimits field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearResourceLimits() {
      return resourceLimits(Optional.empty());
    }

    /**
     * Setter for secretEnv.
     *
     * <p>secretEnv: Optional. Environment variables where the value is a secret in Secret Manager.
     * Secrets must be global secrets in the same project as the Reasoning Engine. At startup (and
     * during deployment validation for service-account-based deployments), the Reasoning Engine
     * accesses the referenced secrets using its configured runtime identity. Grant the Secret
     * Manager Secret Accessor role (`roles/secretmanager.secretAccessor`) on the specific secret to
     * an isolated per-agent identity (`identity_type = AGENT_IDENTITY`) or a dedicated custom
     * `service_account`. When using `AGENT_IDENTITY`, create the Reasoning Engine first without
     * `secret_env`, grant access to its provisioned agent identity (prepend `principal://` to
     * `effective_identity`), and then update the Reasoning Engine to add `secret_env`. WARNING:
     * Avoid granting secret access to the default Vertex AI Reasoning Engine Service Agent
     * (`service-{project_number}@gcp-sa-aiplatform-re.iam.gserviceaccount.com`), which is shared
     * across all Reasoning Engines in the project that do not specify an isolated identity or
     * custom service account; any principal with permission to deploy or update agents in the
     * project can access secrets granted to it. Also restrict `aiplatform.reasoningEngines.update`
     * permissions on `AGENT_IDENTITY` engines.
     */
    @JsonProperty("secretEnv")
    public abstract Builder secretEnv(List<SecretEnvVar> secretEnv);

    /**
     * Setter for secretEnv.
     *
     * <p>secretEnv: Optional. Environment variables where the value is a secret in Secret Manager.
     * Secrets must be global secrets in the same project as the Reasoning Engine. At startup (and
     * during deployment validation for service-account-based deployments), the Reasoning Engine
     * accesses the referenced secrets using its configured runtime identity. Grant the Secret
     * Manager Secret Accessor role (`roles/secretmanager.secretAccessor`) on the specific secret to
     * an isolated per-agent identity (`identity_type = AGENT_IDENTITY`) or a dedicated custom
     * `service_account`. When using `AGENT_IDENTITY`, create the Reasoning Engine first without
     * `secret_env`, grant access to its provisioned agent identity (prepend `principal://` to
     * `effective_identity`), and then update the Reasoning Engine to add `secret_env`. WARNING:
     * Avoid granting secret access to the default Vertex AI Reasoning Engine Service Agent
     * (`service-{project_number}@gcp-sa-aiplatform-re.iam.gserviceaccount.com`), which is shared
     * across all Reasoning Engines in the project that do not specify an isolated identity or
     * custom service account; any principal with permission to deploy or update agents in the
     * project can access secrets granted to it. Also restrict `aiplatform.reasoningEngines.update`
     * permissions on `AGENT_IDENTITY` engines.
     */
    @CanIgnoreReturnValue
    public Builder secretEnv(SecretEnvVar... secretEnv) {
      return secretEnv(Arrays.asList(secretEnv));
    }

    /**
     * Setter for secretEnv builder.
     *
     * <p>secretEnv: Optional. Environment variables where the value is a secret in Secret Manager.
     * Secrets must be global secrets in the same project as the Reasoning Engine. At startup (and
     * during deployment validation for service-account-based deployments), the Reasoning Engine
     * accesses the referenced secrets using its configured runtime identity. Grant the Secret
     * Manager Secret Accessor role (`roles/secretmanager.secretAccessor`) on the specific secret to
     * an isolated per-agent identity (`identity_type = AGENT_IDENTITY`) or a dedicated custom
     * `service_account`. When using `AGENT_IDENTITY`, create the Reasoning Engine first without
     * `secret_env`, grant access to its provisioned agent identity (prepend `principal://` to
     * `effective_identity`), and then update the Reasoning Engine to add `secret_env`. WARNING:
     * Avoid granting secret access to the default Vertex AI Reasoning Engine Service Agent
     * (`service-{project_number}@gcp-sa-aiplatform-re.iam.gserviceaccount.com`), which is shared
     * across all Reasoning Engines in the project that do not specify an isolated identity or
     * custom service account; any principal with permission to deploy or update agents in the
     * project can access secrets granted to it. Also restrict `aiplatform.reasoningEngines.update`
     * permissions on `AGENT_IDENTITY` engines.
     */
    @CanIgnoreReturnValue
    public Builder secretEnv(SecretEnvVar.Builder... secretEnvBuilders) {
      return secretEnv(
          Arrays.asList(secretEnvBuilders).stream()
              .map(SecretEnvVar.Builder::build)
              .collect(toImmutableList()));
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder secretEnv(Optional<List<SecretEnvVar>> secretEnv);

    /** Clears the value of secretEnv field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearSecretEnv() {
      return secretEnv(Optional.empty());
    }

    /**
     * Setter for agentGatewayConfig.
     *
     * <p>agentGatewayConfig: Optional. Agent Gateway configuration for the Reasoning Engine
     * deployment.
     */
    @JsonProperty("agentGatewayConfig")
    public abstract Builder agentGatewayConfig(
        ReasoningEngineSpecDeploymentSpecAgentGatewayConfig agentGatewayConfig);

    /**
     * Setter for agentGatewayConfig builder.
     *
     * <p>agentGatewayConfig: Optional. Agent Gateway configuration for the Reasoning Engine
     * deployment.
     */
    @CanIgnoreReturnValue
    public Builder agentGatewayConfig(
        ReasoningEngineSpecDeploymentSpecAgentGatewayConfig.Builder agentGatewayConfigBuilder) {
      return agentGatewayConfig(agentGatewayConfigBuilder.build());
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder agentGatewayConfig(
        Optional<ReasoningEngineSpecDeploymentSpecAgentGatewayConfig> agentGatewayConfig);

    /** Clears the value of agentGatewayConfig field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearAgentGatewayConfig() {
      return agentGatewayConfig(Optional.empty());
    }

    /**
     * Setter for keepAliveProbe.
     *
     * <p>keepAliveProbe: Optional. Specifies the configuration for keep-alive probe. Contains
     * configuration on a specified endpoint that a deployment host should use to keep the container
     * alive based on the probe settings. Pass an empty message (`{}`) to use the default keep-alive
     * probe (`max_seconds = 3600`), which is supported for `AdkApp` (`agent_framework =
     * "google-adk"`) deployments. Custom `http_get` and `max_seconds` settings are only supported
     * when deploying via `ContainerSpec` or `SourceCodeSpec.ImageSpec`.
     */
    @JsonProperty("keepAliveProbe")
    public abstract Builder keepAliveProbe(KeepAliveProbe keepAliveProbe);

    /**
     * Setter for keepAliveProbe builder.
     *
     * <p>keepAliveProbe: Optional. Specifies the configuration for keep-alive probe. Contains
     * configuration on a specified endpoint that a deployment host should use to keep the container
     * alive based on the probe settings. Pass an empty message (`{}`) to use the default keep-alive
     * probe (`max_seconds = 3600`), which is supported for `AdkApp` (`agent_framework =
     * "google-adk"`) deployments. Custom `http_get` and `max_seconds` settings are only supported
     * when deploying via `ContainerSpec` or `SourceCodeSpec.ImageSpec`.
     */
    @CanIgnoreReturnValue
    public Builder keepAliveProbe(KeepAliveProbe.Builder keepAliveProbeBuilder) {
      return keepAliveProbe(keepAliveProbeBuilder.build());
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder keepAliveProbe(Optional<KeepAliveProbe> keepAliveProbe);

    /** Clears the value of keepAliveProbe field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearKeepAliveProbe() {
      return keepAliveProbe(Optional.empty());
    }

    public abstract ReasoningEngineSpecDeploymentSpec build();
  }

  /** Deserializes a JSON string to a ReasoningEngineSpecDeploymentSpec object. */
  @ExcludeFromGeneratedCoverageReport
  public static ReasoningEngineSpecDeploymentSpec fromJson(String jsonString) {
    return JsonSerializable.fromJsonString(jsonString, ReasoningEngineSpecDeploymentSpec.class);
  }
}
