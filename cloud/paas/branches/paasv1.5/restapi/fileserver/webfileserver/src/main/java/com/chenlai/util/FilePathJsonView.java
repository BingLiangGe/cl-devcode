package com.chenlai.util;

import java.util.Map;

import org.springframework.web.servlet.view.json.MappingJackson2JsonView;

public class FilePathJsonView extends MappingJackson2JsonView {
	protected Object filterModel(Map<String, Object> model) {  
        Map<?, ?> result = (Map<?, ?>) super.filterModel(model);  
            return result;  
    }  
}
