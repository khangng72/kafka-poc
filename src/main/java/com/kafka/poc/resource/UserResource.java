package com.kafka.poc.resource;

import com.kafka.poc.entity.UserMessage;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@Path("/users")
public class UserResource {

    @Inject
    @Channel("user-registration")
    Emitter<String> userEmitter;

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public String registerUser(UserMessage user) {
        String message = user.getName() + "," + user.getEmail();
        userEmitter.send(message);
        return "User registered: " + message;
    }

}
