package jar.mapper;

import org.springframework.stereotype.Component;

import jar.domain.User;
import jar.dto.UserCreateRequest;
import jar.dto.UserResponse;

@Component
public class UserMapper {
	public User toEntity(UserCreateRequest request) {
		
		return new User(request.getEmail(), request.getFullName());
	};
	
	
	public UserResponse toResponse(User user) {
		
		UserResponse response = new UserResponse();
		response.setId(user.getId());
		response.setEmail(user.getEmail());
	    response.setFullName(user.getFullName()); 
	    response.setCreatedAt(user.getCreatedAt());
	    return response;
		
	};
}
