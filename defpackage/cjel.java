package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjel {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static aubq a(cjgr cjgrVar, cjju cjjuVar) {
        aubp aubpVar;
        aubn aubnVar = (aubn) aubq.a.createBuilder();
        int i = cjjuVar.b;
        int iA = cjjt.a(i);
        if (iA == 0) {
            throw null;
        }
        int i2 = iA - 1;
        if (i2 == 0) {
            String str = (i == 1 ? (cjjp) cjjuVar.c : cjjp.a).c;
            aubnVar.copyOnWrite();
            aubq aubqVar = (aubq) aubnVar.instance;
            str.getClass();
            aubqVar.b |= 2;
            aubqVar.d = str;
        } else {
            if (i2 != 1) {
                throw new IllegalArgumentException("Conversation type not supported");
            }
            String strSubstring = (i == 2 ? (cjme) cjjuVar.c : cjme.a).c;
            aubnVar.copyOnWrite();
            aubq aubqVar2 = (aubq) aubnVar.instance;
            strSubstring.getClass();
            aubqVar2.b |= 2;
            aubqVar2.d = strSubstring;
            int iA2 = cjgq.a(cjgrVar.c);
            if (iA2 != 0 && iA2 == 4) {
                if (strSubstring.startsWith("sip")) {
                    strSubstring = strSubstring.substring(4);
                }
                int iIndexOf = strSubstring.indexOf(59);
                if (iIndexOf >= 0) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                aubnVar.copyOnWrite();
                aubq aubqVar3 = (aubq) aubnVar.instance;
                strSubstring.getClass();
                aubqVar3.b |= 2;
                aubqVar3.d = strSubstring;
            }
        }
        int i3 = cjjuVar.b;
        if (i3 == 1) {
            aubpVar = aubp.PHONE;
        } else if (i3 != 2) {
            aubpVar = aubp.UNKNOWN_TYPE;
        } else {
            int i4 = cjgrVar.c;
            int iA3 = cjgq.a(i4);
            if (iA3 != 0 && iA3 == 4) {
                aubpVar = aubp.BOT;
            } else {
                int iA4 = cjgq.a(i4);
                if (iA4 != 0 && iA4 == 3) {
                    aubpVar = aubp.GROUP;
                }
            }
        }
        aubnVar.copyOnWrite();
        aubq aubqVar4 = (aubq) aubnVar.instance;
        aubqVar4.c = aubpVar.f;
        aubqVar4.b |= 1;
        return (aubq) aubnVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cjju b(aubq aubqVar) {
        aubp aubpVarB = aubp.b(aubqVar.c);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        int iOrdinal = aubpVarB.ordinal();
        if (iOrdinal == 1) {
            cjjs cjjsVar = (cjjs) cjju.a.createBuilder();
            cjjo cjjoVar = (cjjo) cjjp.a.createBuilder();
            String str = aubqVar.d;
            cjjoVar.copyOnWrite();
            cjjp cjjpVar = (cjjp) cjjoVar.instance;
            str.getClass();
            cjjpVar.b |= 1;
            cjjpVar.c = str;
            cjjsVar.copyOnWrite();
            cjju cjjuVar = (cjju) cjjsVar.instance;
            cjjp cjjpVar2 = (cjjp) cjjoVar.build();
            cjjpVar2.getClass();
            cjjuVar.c = cjjpVar2;
            cjjuVar.b = 1;
            return (cjju) cjjsVar.build();
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal == 4) {
                throw new UnsupportedOperationException("Emergency ChatEndpoint to RcsDestinationId not yet supported.");
            }
            aubp aubpVarB2 = aubp.b(aubqVar.c);
            if (aubpVarB2 == null) {
                aubpVarB2 = aubp.UNKNOWN_TYPE;
            }
            throw new IllegalArgumentException("ChatEndpoint type not supported: " + aubpVarB2.f);
        }
        cjjs cjjsVar2 = (cjjs) cjju.a.createBuilder();
        cjmd cjmdVar = (cjmd) cjme.a.createBuilder();
        String str2 = aubqVar.d;
        cjmdVar.copyOnWrite();
        cjme cjmeVar = (cjme) cjmdVar.instance;
        str2.getClass();
        cjmeVar.b = 1 | cjmeVar.b;
        cjmeVar.c = str2;
        cjjsVar2.copyOnWrite();
        cjju cjjuVar2 = (cjju) cjjsVar2.instance;
        cjme cjmeVar2 = (cjme) cjmdVar.build();
        cjmeVar2.getClass();
        cjjuVar2.c = cjmeVar2;
        cjjuVar2.b = 2;
        return (cjju) cjjsVar2.build();
    }
}
