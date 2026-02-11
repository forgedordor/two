package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nqu extends nqm {
    private static final Pattern a = Pattern.compile("(.+?)='(.*?)';", 32);
    private final CharsetDecoder b = StandardCharsets.UTF_8.newDecoder();
    private final CharsetDecoder c = StandardCharsets.ISO_8859_1.newDecoder();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String c(ByteBuffer byteBuffer) {
        String string;
        try {
            return this.b.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                string = this.c.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                string = null;
            } catch (Throwable th) {
                this.c.reset();
                byteBuffer.rewind();
                throw th;
            }
            this.c.reset();
            byteBuffer.rewind();
            return string;
        } finally {
            this.b.reset();
            byteBuffer.rewind();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    @Override // defpackage.nqm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final mbt b(nql nqlVar, ByteBuffer byteBuffer) {
        char c;
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new mbt(new nqw(bArr, null, null));
        }
        Matcher matcher = a.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strC2 = ejuf.c(strGroup);
                int iHashCode = strC2.hashCode();
                if (iHashCode != -315603473) {
                    c = (iHashCode == 1646559960 && strC2.equals("streamtitle")) ? (char) 0 : (char) 65535;
                    if (c != 0) {
                        str = strGroup2;
                    } else if (c == 1) {
                        str2 = strGroup2;
                    }
                } else {
                    if (strC2.equals("streamurl")) {
                        c = 1;
                    }
                    if (c != 0) {
                    }
                }
            }
        }
        return new mbt(new nqw(bArr, str, str2));
    }
}
