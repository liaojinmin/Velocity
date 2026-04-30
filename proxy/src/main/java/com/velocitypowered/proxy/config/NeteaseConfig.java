/*
 * Copyright (C) 2018-2023 Velocity Contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.velocitypowered.proxy.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import org.jetbrains.annotations.NotNull;


/**
 * velocity
 * com.velocitypowered.proxy.config
 *
 * @author 老廖
 * @since 2026/4/30 09:17
 */
public class NeteaseConfig {

  private static final Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

  private static boolean isLoader = false;

  private static NeteaseConfig neteaseConfig = null;

  /**
   * 加载配置.
   * 如果配置文件不存在，将创建默认配置文件。
   */
  public static void loader() {
    if (isLoader) {
      return;
    }
    if (neteaseConfig == null) {
      try {
        File file = new File("netease.json");
        if (file.exists()) {
          String s = Files.readString(file.toPath(), StandardCharsets.UTF_8);
          neteaseConfig = gson.fromJson(s, NeteaseConfig.class);
        } else {
          neteaseConfig = new NeteaseConfig();
          Files.writeString(file.toPath(), gson.toJson(neteaseConfig), StandardCharsets.UTF_8);
        }
        isLoader = true;
      } catch (IOException e) {
        throw new RuntimeException(e);
      }
    }
  }

  /**
   * 获取网易验证配置文件.
   *
   * @return 配置文件
   */
  public static NeteaseConfig getNeteaseConfig() {
    return neteaseConfig;
  }

  /**
   * 认证链接.
   *
   * <p>正式环境：http://x19authserver.nie.netease.com/check
   *
   * <p>测试环境：http://x19authexpr.nie.netease.com/check
   *
   * <p>1.20版本请使用以下接口：
   *
   * <p>正式环境：https://x19apigatewayobt.nie.netease.com/pcauth/check
   *
   * <p>测试环境：https://x19apigatewayexpr.nie.netease.com/pcauth/check
   *
   * <p>另有外网测试认证接口：
   *
   * <p>http://x19authtest.nie.netease.com/check
   *
   * <p>对应接入test版bc认证，通常情况下不使用，需要启用时会另行沟通
   */
  @SuppressWarnings("JavadocLinkAsPlainText")
  @NotNull
  private final String authUrl = "http://192.168.0.100:9999/check";

  /**
   * 网络服游戏 gameId.
   */
  @NotNull
  private final String gameId = "12345678901234567";

  private boolean enable = false;

  public @NotNull String getAuthUrl() {
    return authUrl;
  }

  public @NotNull String getGameId() {
    return gameId;
  }

  public boolean isEnable() {
    return enable;
  }

  public void setEnable(boolean enable) {
    this.enable = enable;
  }
}
