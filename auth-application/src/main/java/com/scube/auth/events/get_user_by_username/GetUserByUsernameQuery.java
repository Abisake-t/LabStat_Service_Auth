package com.scube.auth.events.get_user_by_username;

import com.scube.rabbit.core.fanout.IRabbitFanoutPubSubRpc;

public record GetUserByUsernameQuery(String username) implements IRabbitFanoutPubSubRpc<GetUserByUsernameQueryResponse> {
}
