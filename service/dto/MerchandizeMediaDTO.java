package com.blute.fearth.service.dto;

import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.blute.fearth.domain.enumeration.Status;

public class MerchandizeMediaDTO {

	private Long id;

	@NotNull
	@Size(max = 50)
	private String mname;

	@NotNull
	@Size(max = 255)
	private String mdesc;

	@NotNull
	private Float mprice;

	private Float moffer;

	private Status status;

	private MediaGrpDTO mediagrp;

	private List<MediaDTO> medias;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMname() {
		return mname;
	}

	public void setMname(String mname) {
		this.mname = mname;
	}

	public String getMdesc() {
		return mdesc;
	}

	public void setMdesc(String mdesc) {
		this.mdesc = mdesc;
	}

	public Float getMprice() {
		return mprice;
	}

	public void setMprice(Float mprice) {
		this.mprice = mprice;
	}

	public Float getMoffer() {
		return moffer;
	}

	public void setMoffer(Float moffer) {
		this.moffer = moffer;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public MediaGrpDTO getMediagrp() {
		return mediagrp;
	}

	public void setMediagrp(MediaGrpDTO mediagrp) {
		this.mediagrp = mediagrp;
	}

	public List<MediaDTO> getMedias() {
		return medias;
	}

	public void setMedias(List<MediaDTO> medias) {
		this.medias = medias;
	}

	@Override
	public String toString() {
		return "MerchandizeMediaDTO [id=" + id + ", mname=" + mname + ", mdesc=" + mdesc + ", mprice=" + mprice
				+ ", moffer=" + moffer + ", status=" + status + ", mediagrp=" + mediagrp + ", medias=" + medias + "]";
	}

}

