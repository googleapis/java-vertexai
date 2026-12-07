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

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.api.core.InternalApi;
import com.google.auto.value.AutoValue;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.genai.JsonSerializable;
import java.util.Optional;

/** Parameters for creating a top-level Memory Bank resource. */
@AutoValue
@InternalApi
@JsonDeserialize(builder = CreateMemoryBankResourceRequestParameters.Builder.class)
public abstract class CreateMemoryBankResourceRequestParameters extends JsonSerializable {
  /** */
  @JsonProperty("managedSemanticMemoryConfig")
  public abstract Optional<ManagedSemanticMemoryConfig> managedSemanticMemoryConfig();

  /** */
  @JsonProperty("config")
  public abstract Optional<CreateMemoryBankConfig> config();

  /** Instantiates a builder for CreateMemoryBankResourceRequestParameters. */
  @ExcludeFromGeneratedCoverageReport
  public static Builder builder() {
    return new AutoValue_CreateMemoryBankResourceRequestParameters.Builder();
  }

  /** Creates a builder with the same values as this instance. */
  public abstract Builder toBuilder();

  /** Builder for CreateMemoryBankResourceRequestParameters. */
  @AutoValue.Builder
  public abstract static class Builder {
    /**
     * For internal usage. Please use `CreateMemoryBankResourceRequestParameters.builder()` for
     * instantiation.
     */
    @JsonCreator
    private static Builder create() {
      return new AutoValue_CreateMemoryBankResourceRequestParameters.Builder();
    }

    /**
     * Setter for managedSemanticMemoryConfig.
     *
     * <p>managedSemanticMemoryConfig:
     */
    @JsonProperty("managedSemanticMemoryConfig")
    public abstract Builder managedSemanticMemoryConfig(
        ManagedSemanticMemoryConfig managedSemanticMemoryConfig);

    /**
     * Setter for managedSemanticMemoryConfig builder.
     *
     * <p>managedSemanticMemoryConfig:
     */
    @CanIgnoreReturnValue
    public Builder managedSemanticMemoryConfig(
        ManagedSemanticMemoryConfig.Builder managedSemanticMemoryConfigBuilder) {
      return managedSemanticMemoryConfig(managedSemanticMemoryConfigBuilder.build());
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder managedSemanticMemoryConfig(
        Optional<ManagedSemanticMemoryConfig> managedSemanticMemoryConfig);

    /** Clears the value of managedSemanticMemoryConfig field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearManagedSemanticMemoryConfig() {
      return managedSemanticMemoryConfig(Optional.empty());
    }

    /**
     * Setter for config.
     *
     * <p>config:
     */
    @JsonProperty("config")
    public abstract Builder config(CreateMemoryBankConfig config);

    /**
     * Setter for config builder.
     *
     * <p>config:
     */
    @CanIgnoreReturnValue
    public Builder config(CreateMemoryBankConfig.Builder configBuilder) {
      return config(configBuilder.build());
    }

    @ExcludeFromGeneratedCoverageReport
    abstract Builder config(Optional<CreateMemoryBankConfig> config);

    /** Clears the value of config field. */
    @ExcludeFromGeneratedCoverageReport
    @CanIgnoreReturnValue
    public Builder clearConfig() {
      return config(Optional.empty());
    }

    public abstract CreateMemoryBankResourceRequestParameters build();
  }

  /** Deserializes a JSON string to a CreateMemoryBankResourceRequestParameters object. */
  @ExcludeFromGeneratedCoverageReport
  public static CreateMemoryBankResourceRequestParameters fromJson(String jsonString) {
    return JsonSerializable.fromJsonString(
        jsonString, CreateMemoryBankResourceRequestParameters.class);
  }
}
