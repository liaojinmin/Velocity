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

package com.velocitypowered.proxy.connection.util;

import com.velocitypowered.api.util.GameProfile;
import java.util.List;

/**
 * 网易接口响应结果封装.
 *
 * <p>用于表示从网易服务端返回的玩家信息查询结果，包括状态码、提示信息、
 * 详细描述以及玩家实体数据。
 *
 * @param code 响应状态码
 * @param message 响应消息
 * @param details 详细描述信息
 * @param entity 玩家实体信息
 * @author 老廖
 * @since 2026/4/30 09:32
 */
public record NeteaseResponse(
        Integer code,
        String message,
        String details,
        NeteaseResponse.Entity entity
) {

  /**
   * 玩家实体信息.
   *
   * <p>包含玩家唯一标识、名称以及皮肤属性等数据。
   *
   * @param id 玩家 UUID
   * @param name 玩家名称
   * @param properties 玩家皮肤属性列表
   */
  public record Entity(
          String id,
          String name,
          List<GameProfile.Property> properties
  ) {
  }

}
