package a.b.c.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//비즈니스로직
//repository와 통신
@Service
public class UserServiceImpl implements UserService {
	
	private final UserRepository repository;
	
	@Autowired
	public UserServiceImpl(UserRepository repository) {
		this.repository = repository;
	}

	@Override
	public int insertUsersOne(UserVO vo) {
		return repository.insertUsersOne(vo);
	}

	@Override
	public UserVO selectUsersOne(UserVO vo) {
		return repository.selectUsersOne(vo);
	}

	@Override
	public int selectUsersCntById(String id) {
		return repository.selectUsersCntById(id);
	}

}
