package net.skds.lib2.misc.clazz.classbuilder;

import java.util.List;

public final class CBStaticInit extends CBMethod {

	public CBStaticInit(CodeBody body) {
		super("<cinit>", 0, CBType.VOID, null, null, null, body);
	}

	public CBStaticInit(List<String> body) {
		this(new CodeBody(body));
	}

	@Override
	public void write(StringBuilder sb) {
		if (body != null) {
			sb.append("static");
			writeMethod(sb);
		}
	}

	@Override
	protected void writeMethod(StringBuilder sb) {
		sb.append(" {");
		TextClassBuilder.writeTabbed2(body.write(), sb);
		sb.append("}");
	}
}
