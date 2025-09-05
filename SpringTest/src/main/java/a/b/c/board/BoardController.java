package a.b.c.board;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

//게시판에 대한 모든 요청을 처리하는 컨트롤러
@Controller
public class BoardController {
	//1.게시글 작성화면 컨트롤러
	//요청을 받으면 jsp화면으로 포워딩
	
	//@RequestMapping("/write")
	///write get, post요청이 왔을 때 응답
	
	@RequestMapping(value="/write", method=RequestMethod.GET)
	public String write(){
		return "board/write";
		///WEB-INF/views/board/write.jsp로 포워딩
	}
}
