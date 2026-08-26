package timestamp.webapp.dto;

public record DateResponse(long unix, String utc) {

	public long getUnix() {
		return unix;
	}

	public String getUtc() {
		return utc;
	}

}
