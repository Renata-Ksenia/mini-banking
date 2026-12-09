package jar.service;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import jar.domain.User;
import jar.dto.UserCreateRequest;
import jar.dto.UserResponse;
import jar.mapper.UserMapper;
import jar.repository.IUserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final IUserRepository userRepository;
	private final UserMapper userMapper;
	
	@Transactional
	public UserResponse createUser(UserCreateRequest request) {
		
		if(userRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new RuntimeException("The User with such email is already exsist: " + request.getEmail());
		}
		
		User user = userMapper.toEntity(request);
		
		User savedUser = userRepository.save(user);
		
		return userMapper.toResponse(savedUser);
	}
	
	
}
