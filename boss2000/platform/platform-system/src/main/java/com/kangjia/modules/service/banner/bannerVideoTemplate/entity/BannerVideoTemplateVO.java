package com.kangjia.modules.service.banner.bannerVideoTemplate.entity;

import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 视频模板
 * @Date:   2021-01-25
 * @Version: V1.0
 */
@Data
@TableName("banner_video_template")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="banner_video_template对象", description="视频模板")
public class BannerVideoTemplateVO extends BannerVideoTemplate {
	private Integer companyId;
  
}
