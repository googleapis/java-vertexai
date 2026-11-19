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

package com.google.cloud.agentplatform;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.cloud.agentplatform.types.CreateMemoryBankConfig;
import com.google.cloud.agentplatform.types.CreateMemoryBankRequestParameters;
import com.google.cloud.agentplatform.types.CreateMemoryBankResourceRequestParameters;
import com.google.cloud.agentplatform.types.DeleteMemoryBankConfig;
import com.google.cloud.agentplatform.types.DeleteMemoryBankOperation;
import com.google.cloud.agentplatform.types.DeleteMemoryBankRequestParameters;
import com.google.cloud.agentplatform.types.GetMemoryBankConfig;
import com.google.cloud.agentplatform.types.GetMemoryBankOperationConfig;
import com.google.cloud.agentplatform.types.GetMemoryBankOperationParameters;
import com.google.cloud.agentplatform.types.GetMemoryBankRequestParameters;
import com.google.cloud.agentplatform.types.IngestEventsConfig;
import com.google.cloud.agentplatform.types.IngestEventsRequestParameters;
import com.google.cloud.agentplatform.types.IngestionDirectContentsSource;
import com.google.cloud.agentplatform.types.ListMemoryBanksConfig;
import com.google.cloud.agentplatform.types.ListMemoryBanksRequestParameters;
import com.google.cloud.agentplatform.types.ListMemoryBanksResponse;
import com.google.cloud.agentplatform.types.ListReasoningEnginesResponse;
import com.google.cloud.agentplatform.types.ManagedSemanticMemoryConfig;
import com.google.cloud.agentplatform.types.MemoryBank;
import com.google.cloud.agentplatform.types.MemoryBankIngestEventsOperation;
import com.google.cloud.agentplatform.types.MemoryBankOperation;
import com.google.cloud.agentplatform.types.MemoryGenerationTriggerConfig;
import com.google.cloud.agentplatform.types.ReasoningEngine;
import com.google.cloud.agentplatform.types.ReasoningEngineContextSpecMemoryBankConfig;
import com.google.cloud.agentplatform.types.UpdateMemoryBankConfig;
import com.google.cloud.agentplatform.types.UpdateMemoryBankRequestParameters;
import com.google.cloud.agentplatform.types.UpdateMemoryBankResourceRequestParameters;
import com.google.genai.ApiClient;
import com.google.genai.ApiResponse;
import com.google.genai.Common;
import com.google.genai.Common.BuiltRequest;
import com.google.genai.JsonSerializable;
import com.google.genai.errors.GenAiIOException;
import com.google.genai.types.HttpOptions;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import okhttp3.ResponseBody;

public final class MemoryBanks {
  public final Memories memories;

  final ApiClient apiClient;

  public MemoryBanks(ApiClient apiClient) {
    this.apiClient = apiClient;
    this.memories = new Memories(apiClient);
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createMemoryBankConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"description"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"description"},
          Common.getValueByPath(fromObject, new String[] {"description"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"encryptionSpec"},
          Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createMemoryBankRequestParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"memoryBankConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"context_spec", "memory_bank_config"},
          reasoningEngineContextSpecMemoryBankConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"memoryBankConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          createMemoryBankConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode createMemoryBankResourceRequestParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"managedSemanticMemoryConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"managedSemanticMemoryConfig"},
          managedSemanticMemoryConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"managedSemanticMemoryConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          createMemoryBankConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode deleteMemoryBankRequestParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"force"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"force"},
          Common.getValueByPath(fromObject, new String[] {"force"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode getMemoryBankOperationParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"operationName"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"_url", "operationName"},
          Common.getValueByPath(fromObject, new String[] {"operationName"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode getMemoryBankRequestParametersToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode ingestEventsConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"forceFlush"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"forceFlush"},
          Common.getValueByPath(fromObject, new String[] {"forceFlush"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"revisionLabels"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"revisionLabels"},
          Common.getValueByPath(fromObject, new String[] {"revisionLabels"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"revisionExpireTime"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"revisionExpireTime"},
          Common.getValueByPath(fromObject, new String[] {"revisionExpireTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"revisionTtl"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"revisionTtl"},
          Common.getValueByPath(fromObject, new String[] {"revisionTtl"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"disableMemoryRevisions"},
          Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"metadata"},
          Common.getValueByPath(fromObject, new String[] {"metadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadataMergeStrategy"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"metadataMergeStrategy"},
          Common.getValueByPath(fromObject, new String[] {"metadataMergeStrategy"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode ingestEventsRequestParametersToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"streamId"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"streamId"},
          Common.getValueByPath(fromObject, new String[] {"streamId"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"directContentsSource"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"directContentsSource"},
          Common.getValueByPath(fromObject, new String[] {"directContentsSource"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"scope"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"scope"},
          Common.getValueByPath(fromObject, new String[] {"scope"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"generationTriggerConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"generationTriggerConfig"},
          Common.getValueByPath(fromObject, new String[] {"generationTriggerConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          ingestEventsConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listMemoryBanksConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"pageSize"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"_query", "pageSize"},
          Common.getValueByPath(fromObject, new String[] {"pageSize"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"pageToken"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"_query", "pageToken"},
          Common.getValueByPath(fromObject, new String[] {"pageToken"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listMemoryBanksRequestParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          listMemoryBanksConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listMemoryBanksResponseFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"memoryBanks"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"memoryBanks"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(memoryBankFromVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"memoryBanks"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"nextPageToken"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"nextPageToken"},
          Common.getValueByPath(fromObject, new String[] {"nextPageToken"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode listReasoningEnginesResponseFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"sdkHttpResponse"},
          Common.getValueByPath(fromObject, new String[] {"sdkHttpResponse"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"nextPageToken"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"nextPageToken"},
          Common.getValueByPath(fromObject, new String[] {"nextPageToken"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"reasoningEngines"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"reasoningEngines"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(reasoningEngineFromVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"reasoningEngines"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode managedSemanticMemoryConfigFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"generationConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"generationConfig"},
          Common.getValueByPath(fromObject, new String[] {"generationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"similaritySearchConfig"},
          Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"unstructuredMemoryConfigs"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"unstructuredMemoryConfigs"},
          Common.getValueByPath(fromObject, new String[] {"unstructuredMemoryConfigs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(structuredMemoryConfigFromVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"structuredMemoryConfigs"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"ttlConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"ttlConfig"},
          Common.getValueByPath(fromObject, new String[] {"ttlConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"disableMemoryRevisions"},
          Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode managedSemanticMemoryConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"generationConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"generationConfig"},
          Common.getValueByPath(fromObject, new String[] {"generationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"similaritySearchConfig"},
          Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"unstructuredMemoryConfigs"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"unstructuredMemoryConfigs"},
          Common.getValueByPath(fromObject, new String[] {"unstructuredMemoryConfigs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(structuredMemoryConfigToVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"structuredMemoryConfigs"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"ttlConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"ttlConfig"},
          Common.getValueByPath(fromObject, new String[] {"ttlConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"disableMemoryRevisions"},
          Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode memoryBankFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"managedSemanticMemoryConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"managedSemanticMemoryConfig"},
          managedSemanticMemoryConfigFromVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"managedSemanticMemoryConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"description"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"description"},
          Common.getValueByPath(fromObject, new String[] {"description"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"createTime"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"createTime"},
          Common.getValueByPath(fromObject, new String[] {"createTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"updateTime"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"updateTime"},
          Common.getValueByPath(fromObject, new String[] {"updateTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"encryptionSpec"},
          Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode memoryBankOperationFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"metadata"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"metadata"},
          Common.getValueByPath(fromObject, new String[] {"metadata"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"done"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"done"},
          Common.getValueByPath(fromObject, new String[] {"done"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"error"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"error"},
          Common.getValueByPath(fromObject, new String[] {"error"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"response"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"response"},
          memoryBankFromVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"response"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode reasoningEngineContextSpecFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"memoryBankConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"memoryBankConfig"},
          reasoningEngineContextSpecMemoryBankConfigFromVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"memoryBankConfig"})),
              toObject));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode reasoningEngineContextSpecMemoryBankConfigFromVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"customizationConfigs"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"customizationConfigs"},
          Common.getValueByPath(fromObject, new String[] {"customizationConfigs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"disableMemoryRevisions"},
          Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"generationConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"generationConfig"},
          Common.getValueByPath(fromObject, new String[] {"generationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"similaritySearchConfig"},
          Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"ttlConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"ttlConfig"},
          Common.getValueByPath(fromObject, new String[] {"ttlConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(structuredMemoryConfigFromVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"structuredMemoryConfigs"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode reasoningEngineContextSpecMemoryBankConfigToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"customizationConfigs"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"customizationConfigs"},
          Common.getValueByPath(fromObject, new String[] {"customizationConfigs"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"disableMemoryRevisions"},
          Common.getValueByPath(fromObject, new String[] {"disableMemoryRevisions"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"generationConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"generationConfig"},
          Common.getValueByPath(fromObject, new String[] {"generationConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"similaritySearchConfig"},
          Common.getValueByPath(fromObject, new String[] {"similaritySearchConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"ttlConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"ttlConfig"},
          Common.getValueByPath(fromObject, new String[] {"ttlConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"structuredMemoryConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(structuredMemoryConfigToVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"structuredMemoryConfigs"}, result);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode reasoningEngineFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"encryptionSpec"},
          Common.getValueByPath(fromObject, new String[] {"encryptionSpec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"contextSpec"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"contextSpec"},
          reasoningEngineContextSpecFromVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"contextSpec"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"createTime"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"createTime"},
          Common.getValueByPath(fromObject, new String[] {"createTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"description"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"description"},
          Common.getValueByPath(fromObject, new String[] {"description"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"etag"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"etag"},
          Common.getValueByPath(fromObject, new String[] {"etag"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"labels"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"labels"},
          Common.getValueByPath(fromObject, new String[] {"labels"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"spec"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"spec"},
          Common.getValueByPath(fromObject, new String[] {"spec"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"updateTime"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"updateTime"},
          Common.getValueByPath(fromObject, new String[] {"updateTime"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"trafficConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"trafficConfig"},
          Common.getValueByPath(fromObject, new String[] {"trafficConfig"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"revisionGarbageCollectionStrategy"})
        != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"revisionGarbageCollectionStrategy"},
          Common.getValueByPath(fromObject, new String[] {"revisionGarbageCollectionStrategy"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode structuredMemoryConfigFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"schemaConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"schemaConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            structuredMemorySchemaConfigFromVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"schemaConfigs"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"scopeKeys"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"scopeKeys"},
          Common.getValueByPath(fromObject, new String[] {"scopeKeys"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode structuredMemoryConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"schemaConfigs"}) != null) {
      ArrayNode keyArray =
          (ArrayNode) Common.getValueByPath(fromObject, new String[] {"schemaConfigs"});
      ObjectMapper objectMapper = new ObjectMapper();
      ArrayNode result = objectMapper.createArrayNode();

      for (JsonNode item : keyArray) {
        result.add(
            structuredMemorySchemaConfigToVertex(JsonSerializable.toJsonNode(item), toObject));
      }
      Common.setValueByPath(toObject, new String[] {"schemaConfigs"}, result);
    }

    if (Common.getValueByPath(fromObject, new String[] {"scopeKeys"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"scopeKeys"},
          Common.getValueByPath(fromObject, new String[] {"scopeKeys"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode structuredMemorySchemaConfigFromVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"schema"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"memorySchema"},
          Common.getValueByPath(fromObject, new String[] {"schema"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"id"}) != null) {
      Common.setValueByPath(
          toObject, new String[] {"id"}, Common.getValueByPath(fromObject, new String[] {"id"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"memoryType"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"memoryType"},
          Common.getValueByPath(fromObject, new String[] {"memoryType"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode structuredMemorySchemaConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"memorySchema"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"schema"},
          Common.getValueByPath(fromObject, new String[] {"memorySchema"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"id"}) != null) {
      Common.setValueByPath(
          toObject, new String[] {"id"}, Common.getValueByPath(fromObject, new String[] {"id"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"memoryType"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"memoryType"},
          Common.getValueByPath(fromObject, new String[] {"memoryType"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode updateMemoryBankConfigToVertex(JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();

    if (Common.getValueByPath(fromObject, new String[] {"displayName"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"displayName"},
          Common.getValueByPath(fromObject, new String[] {"displayName"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"description"}) != null) {
      Common.setValueByPath(
          parentObject,
          new String[] {"description"},
          Common.getValueByPath(fromObject, new String[] {"description"}));
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode updateMemoryBankRequestParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"memoryBankConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"context_spec", "memory_bank_config"},
          reasoningEngineContextSpecMemoryBankConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"memoryBankConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          updateMemoryBankConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  @ExcludeFromGeneratedCoverageReport
  ObjectNode updateMemoryBankResourceRequestParametersToVertex(
      JsonNode fromObject, ObjectNode parentObject) {
    ObjectNode toObject = JsonSerializable.objectMapper().createObjectNode();
    if (Common.getValueByPath(fromObject, new String[] {"name"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"_url", "name"},
          Common.getValueByPath(fromObject, new String[] {"name"}));
    }

    if (Common.getValueByPath(fromObject, new String[] {"managedSemanticMemoryConfig"}) != null) {
      Common.setValueByPath(
          toObject,
          new String[] {"managedSemanticMemoryConfig"},
          managedSemanticMemoryConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"managedSemanticMemoryConfig"})),
              toObject));
    }

    if (Common.getValueByPath(fromObject, new String[] {"config"}) != null) {
      JsonNode unused =
          updateMemoryBankConfigToVertex(
              JsonSerializable.toJsonNode(
                  Common.getValueByPath(fromObject, new String[] {"config"})),
              toObject);
    }

    return toObject;
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateCreate(
      ReasoningEngineContextSpecMemoryBankConfig memoryBankConfig, CreateMemoryBankConfig config) {

    CreateMemoryBankRequestParameters.Builder parameterBuilder =
        CreateMemoryBankRequestParameters.builder();

    if (!Common.isZero(memoryBankConfig)) {
      parameterBuilder.memoryBankConfig(memoryBankConfig);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = createMemoryBankRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("reasoningEngines", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBankOperation processResponseForPrivateCreate(
      ApiResponse response, CreateMemoryBankConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = memoryBankOperationFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBankOperation.class);
  }

  public MemoryBankOperation privateCreate(
      ReasoningEngineContextSpecMemoryBankConfig memoryBankConfig, CreateMemoryBankConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateCreate(memoryBankConfig, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateCreate(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateUpdate(
      String name,
      ReasoningEngineContextSpecMemoryBankConfig memoryBankConfig,
      UpdateMemoryBankConfig config) {

    UpdateMemoryBankRequestParameters.Builder parameterBuilder =
        UpdateMemoryBankRequestParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(memoryBankConfig)) {
      parameterBuilder.memoryBankConfig(memoryBankConfig);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = updateMemoryBankRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("{name}", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBankOperation processResponseForPrivateUpdate(
      ApiResponse response, UpdateMemoryBankConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = memoryBankOperationFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBankOperation.class);
  }

  public MemoryBankOperation privateUpdate(
      String name,
      ReasoningEngineContextSpecMemoryBankConfig memoryBankConfig,
      UpdateMemoryBankConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateUpdate(name, memoryBankConfig, config);

    try (ApiResponse response =
        this.apiClient.request(
            "patch", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateUpdate(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateDelete(
      String name, boolean force, DeleteMemoryBankConfig config) {

    DeleteMemoryBankRequestParameters.Builder parameterBuilder =
        DeleteMemoryBankRequestParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(force)) {
      parameterBuilder.force(force);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = deleteMemoryBankRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("{name}", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  DeleteMemoryBankOperation processResponseForPrivateDelete(
      ApiResponse response, DeleteMemoryBankConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, DeleteMemoryBankOperation.class);
  }

  public DeleteMemoryBankOperation privateDelete(
      String name, boolean force, DeleteMemoryBankConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateDelete(name, force, config);

    try (ApiResponse response =
        this.apiClient.request(
            "delete", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateDelete(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateGet(String name, GetMemoryBankConfig config) {

    GetMemoryBankRequestParameters.Builder parameterBuilder =
        GetMemoryBankRequestParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = getMemoryBankRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("{name}", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  ReasoningEngine processResponseForPrivateGet(ApiResponse response, GetMemoryBankConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = reasoningEngineFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, ReasoningEngine.class);
  }

  public ReasoningEngine privateGet(String name, GetMemoryBankConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateGet(name, config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateGet(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateIngestEvents(
      String name,
      String streamId,
      IngestionDirectContentsSource directContentsSource,
      Map<String, String> scope,
      MemoryGenerationTriggerConfig generationTriggerConfig,
      IngestEventsConfig config) {

    IngestEventsRequestParameters.Builder parameterBuilder =
        IngestEventsRequestParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(streamId)) {
      parameterBuilder.streamId(streamId);
    }
    if (!Common.isZero(directContentsSource)) {
      parameterBuilder.directContentsSource(directContentsSource);
    }
    if (!Common.isZero(scope)) {
      parameterBuilder.scope(scope);
    }
    if (!Common.isZero(generationTriggerConfig)) {
      parameterBuilder.generationTriggerConfig(generationTriggerConfig);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = ingestEventsRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("{name}/memories:ingestEvents", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBankIngestEventsOperation processResponseForPrivateIngestEvents(
      ApiResponse response, IngestEventsConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBankIngestEventsOperation.class);
  }

  public MemoryBankIngestEventsOperation privateIngestEvents(
      String name,
      String streamId,
      IngestionDirectContentsSource directContentsSource,
      Map<String, String> scope,
      MemoryGenerationTriggerConfig generationTriggerConfig,
      IngestEventsConfig config) {
    BuiltRequest builtRequest =
        buildRequestForPrivateIngestEvents(
            name, streamId, directContentsSource, scope, generationTriggerConfig, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateIngestEvents(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateList(ListMemoryBanksConfig config) {

    ListMemoryBanksRequestParameters.Builder parameterBuilder =
        ListMemoryBanksRequestParameters.builder();

    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = listMemoryBanksRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("reasoningEngines", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  ListReasoningEnginesResponse processResponseForPrivateList(
      ApiResponse response, ListMemoryBanksConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = listReasoningEnginesResponseFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, ListReasoningEnginesResponse.class);
  }

  public ListReasoningEnginesResponse privateList(ListMemoryBanksConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateList(config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateList(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateGetMemoryBankOperation(
      String operationName, GetMemoryBankOperationConfig config) {

    GetMemoryBankOperationParameters.Builder parameterBuilder =
        GetMemoryBankOperationParameters.builder();

    if (!Common.isZero(operationName)) {
      parameterBuilder.operationName(operationName);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = getMemoryBankOperationParametersToVertex(parameterNode, null);
      path = Common.formatMap("{operationName}", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBankOperation processResponseForPrivateGetMemoryBankOperation(
      ApiResponse response, GetMemoryBankOperationConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = memoryBankOperationFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBankOperation.class);
  }

  public MemoryBankOperation privateGetMemoryBankOperation(
      String operationName, GetMemoryBankOperationConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateGetMemoryBankOperation(operationName, config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateGetMemoryBankOperation(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateCreateMemoryBank(
      ManagedSemanticMemoryConfig managedSemanticMemoryConfig, CreateMemoryBankConfig config) {

    CreateMemoryBankResourceRequestParameters.Builder parameterBuilder =
        CreateMemoryBankResourceRequestParameters.builder();

    if (!Common.isZero(managedSemanticMemoryConfig)) {
      parameterBuilder.managedSemanticMemoryConfig(managedSemanticMemoryConfig);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = createMemoryBankResourceRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("memoryBanks", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBankOperation processResponseForPrivateCreateMemoryBank(
      ApiResponse response, CreateMemoryBankConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = memoryBankOperationFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBankOperation.class);
  }

  public MemoryBankOperation privateCreateMemoryBank(
      ManagedSemanticMemoryConfig managedSemanticMemoryConfig, CreateMemoryBankConfig config) {
    BuiltRequest builtRequest =
        buildRequestForPrivateCreateMemoryBank(managedSemanticMemoryConfig, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateCreateMemoryBank(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateGetMemoryBank(String name, GetMemoryBankConfig config) {

    GetMemoryBankRequestParameters.Builder parameterBuilder =
        GetMemoryBankRequestParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = getMemoryBankRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("{name}", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBank processResponseForPrivateGetMemoryBank(
      ApiResponse response, GetMemoryBankConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = memoryBankFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBank.class);
  }

  public MemoryBank privateGetMemoryBank(String name, GetMemoryBankConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateGetMemoryBank(name, config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateGetMemoryBank(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateListMemoryBanks(ListMemoryBanksConfig config) {

    ListMemoryBanksRequestParameters.Builder parameterBuilder =
        ListMemoryBanksRequestParameters.builder();

    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = listMemoryBanksRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("memoryBanks", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  ListMemoryBanksResponse processResponseForPrivateListMemoryBanks(
      ApiResponse response, ListMemoryBanksConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = listMemoryBanksResponseFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, ListMemoryBanksResponse.class);
  }

  public ListMemoryBanksResponse privateListMemoryBanks(ListMemoryBanksConfig config) {
    BuiltRequest builtRequest = buildRequestForPrivateListMemoryBanks(config);

    try (ApiResponse response =
        this.apiClient.request(
            "get", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateListMemoryBanks(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateUpdateMemoryBank(
      String name,
      ManagedSemanticMemoryConfig managedSemanticMemoryConfig,
      UpdateMemoryBankConfig config) {

    UpdateMemoryBankResourceRequestParameters.Builder parameterBuilder =
        UpdateMemoryBankResourceRequestParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(managedSemanticMemoryConfig)) {
      parameterBuilder.managedSemanticMemoryConfig(managedSemanticMemoryConfig);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = updateMemoryBankResourceRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("{name}", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBankOperation processResponseForPrivateUpdateMemoryBank(
      ApiResponse response, UpdateMemoryBankConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (this.apiClient.vertexAI()) {
      responseNode = memoryBankOperationFromVertex(responseNode, null);
    }

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBankOperation.class);
  }

  public MemoryBankOperation privateUpdateMemoryBank(
      String name,
      ManagedSemanticMemoryConfig managedSemanticMemoryConfig,
      UpdateMemoryBankConfig config) {
    BuiltRequest builtRequest =
        buildRequestForPrivateUpdateMemoryBank(name, managedSemanticMemoryConfig, config);

    try (ApiResponse response =
        this.apiClient.request(
            "patch", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateUpdateMemoryBank(response, config);
    }
  }

  /** A shared buildRequest method for both sync and async methods. */
  BuiltRequest buildRequestForPrivateIngestMemoryBankEvents(
      String name,
      String streamId,
      IngestionDirectContentsSource directContentsSource,
      Map<String, String> scope,
      MemoryGenerationTriggerConfig generationTriggerConfig,
      IngestEventsConfig config) {

    IngestEventsRequestParameters.Builder parameterBuilder =
        IngestEventsRequestParameters.builder();

    if (!Common.isZero(name)) {
      parameterBuilder.name(name);
    }
    if (!Common.isZero(streamId)) {
      parameterBuilder.streamId(streamId);
    }
    if (!Common.isZero(directContentsSource)) {
      parameterBuilder.directContentsSource(directContentsSource);
    }
    if (!Common.isZero(scope)) {
      parameterBuilder.scope(scope);
    }
    if (!Common.isZero(generationTriggerConfig)) {
      parameterBuilder.generationTriggerConfig(generationTriggerConfig);
    }
    if (!Common.isZero(config)) {
      parameterBuilder.config(config);
    }
    JsonNode parameterNode = JsonSerializable.toJsonNode(parameterBuilder.build());

    ObjectNode body;
    String path;
    if (this.apiClient.vertexAI()) {
      body = ingestEventsRequestParametersToVertex(parameterNode, null);
      path = Common.formatMap("{name}:ingestEvents", body.get("_url"));
    } else {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }
    body.remove("_url");

    JsonNode queryParams = body.get("_query");
    if (queryParams != null) {
      body.remove("_query");
      path = String.format("%s?%s", path, Common.urlEncode((ObjectNode) queryParams));
    }

    // TODO: Remove the hack that removes config.
    Optional<HttpOptions> requestHttpOptions = Optional.empty();
    if (config != null) {
      requestHttpOptions = config.httpOptions();
    }

    return new BuiltRequest(path, JsonSerializable.toJsonString(body), requestHttpOptions);
  }

  /** A shared processResponse function for both sync and async methods. */
  MemoryBankIngestEventsOperation processResponseForPrivateIngestMemoryBankEvents(
      ApiResponse response, IngestEventsConfig config) {
    ResponseBody responseBody = response.getBody();
    String responseString;
    try {
      responseString = responseBody.string();
    } catch (IOException e) {
      throw new GenAiIOException("Failed to read HTTP response.", e);
    }

    JsonNode responseNode = JsonSerializable.stringToJsonNode(responseString);

    if (!this.apiClient.vertexAI()) {
      throw new UnsupportedOperationException(
          "This method is only supported in Gemini Enterprise Agent Platform mode, not in Gemini"
              + " Developer API mode.");
    }

    return JsonSerializable.fromJsonNode(responseNode, MemoryBankIngestEventsOperation.class);
  }

  public MemoryBankIngestEventsOperation privateIngestMemoryBankEvents(
      String name,
      String streamId,
      IngestionDirectContentsSource directContentsSource,
      Map<String, String> scope,
      MemoryGenerationTriggerConfig generationTriggerConfig,
      IngestEventsConfig config) {
    BuiltRequest builtRequest =
        buildRequestForPrivateIngestMemoryBankEvents(
            name, streamId, directContentsSource, scope, generationTriggerConfig, config);

    try (ApiResponse response =
        this.apiClient.request(
            "post", builtRequest.path(), builtRequest.body(), builtRequest.httpOptions())) {
      return processResponseForPrivateIngestMemoryBankEvents(response, config);
    }
  }
}
