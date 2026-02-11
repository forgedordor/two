package defpackage;

import android.net.Uri;
import android.text.format.DateUtils;
import com.google.android.apps.messaging.replies.snippet.RepliedToDataAdapter;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahsd implements ahrc {
    private static final eksp a = eksp.c("BugleReplies");
    private static final ahsa b;
    private final ahsl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ahrz ahrzVar = (ahrz) ahsa.a.createBuilder();
        ahrzVar.getClass();
        ahrf ahrfVar = (ahrf) ahrg.a.createBuilder();
        ahrfVar.getClass();
        ahri ahriVar = (ahri) ahrj.a.createBuilder();
        ahriVar.getClass();
        ahrk.c(4, ahriVar);
        ahrh.b(ahrk.a(ahriVar), ahrfVar);
        ahse.b(ahrh.a(ahrfVar), ahrzVar);
        b = ahse.a(ahrzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahsd(fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2, ahsl ahslVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        this.c = ahslVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:69:0x027d  */
    @Override // defpackage.ahrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RepliedToDataAdapter a(ahqh ahqhVar) {
        ahrg ahrgVarA;
        String str;
        String str2;
        ahrj ahrjVarB;
        ahsa ahsaVarA;
        if (ahqhVar instanceof ahqf) {
            ((eksl) a.h()).q("MessageRepliesQueryResult is an AbsentRepliedToMessage");
            ahsaVarA = b;
        } else {
            if (!(ahqhVar instanceof ahqo)) {
                throw new fctg();
            }
            ahqo ahqoVar = (ahqo) ahqhVar;
            ahsh ahshVarA = ahsi.a(ahqoVar);
            a.n().t("Extracting RepliedToData for snippet type %s", ahshVarA);
            ahrz ahrzVar = (ahrz) ahsa.a.createBuilder();
            ahrzVar.getClass();
            String strB = ahqoVar.a.b();
            strB.getClass();
            ahrzVar.copyOnWrite();
            ((ahsa) ahrzVar.instance).c = strB;
            ahqn ahqnVar = ahqoVar.c;
            ahrzVar.copyOnWrite();
            ((ahsa) ahrzVar.instance).d = ahqnVar.a;
            switch (ahshVarA.ordinal()) {
                case 0:
                    ahrgVarA = ahsk.a(ahqoVar);
                    break;
                case 1:
                    ahrgVarA = ahsm.a(ahqoVar);
                    break;
                case 2:
                    ahsl ahslVar = this.c;
                    ahsh ahshVarA2 = ahsi.a(ahqoVar);
                    if (ahshVarA2 != ahsh.c) {
                        Objects.toString(ahshVarA2);
                        throw new IllegalArgumentException("Using LinkPreviewContentExtractor on snippet type ".concat(String.valueOf(ahshVarA2)));
                    }
                    ahqg ahqgVar = ahqoVar.e;
                    if (ahqgVar == null) {
                        throw new IllegalStateException("Extracting link preview snippet with null linkPreview");
                    }
                    if (ahslVar.a.c()) {
                        long epochMilli = ahslVar.b.f().toEpochMilli();
                        if (!ahqgVar.e && ahqgVar.b > epochMilli && (str = ahqgVar.c) != null && (str2 = ahqgVar.d) != null) {
                            ahrf ahrfVar = (ahrf) ahrg.a.createBuilder();
                            ahrfVar.getClass();
                            ahrh.c(ahqoVar.b(), ahrfVar);
                            ahri ahriVar = (ahri) ahrj.a.createBuilder();
                            ahriVar.getClass();
                            ahrk.b(str, ahriVar);
                            ahrh.b(ahrk.a(ahriVar), ahrfVar);
                            ahru ahruVar = (ahru) ahrv.a.createBuilder();
                            ahruVar.getClass();
                            ahrl ahrlVar = (ahrl) ahrm.a.createBuilder();
                            ahrlVar.getClass();
                            ahrn.b(str2, ahrlVar);
                            ahrw.b(ahrn.a(ahrlVar), ahruVar);
                            ahrh.d(ahrw.a(ahruVar), ahrfVar);
                            ahrgVarA = ahrh.a(ahrfVar);
                            break;
                        } else {
                            ahrgVarA = ahsm.a(ahqoVar);
                            break;
                        }
                    }
                    break;
                case 3:
                    ahsh ahshVarA3 = ahsi.a(ahqoVar);
                    if (ahshVarA3 != ahsh.d) {
                        Objects.toString(ahshVarA3);
                        throw new IllegalArgumentException("Using ImageContentExtractor on snippet type ".concat(String.valueOf(ahshVarA3)));
                    }
                    ahrf ahrfVar2 = (ahrf) ahrg.a.createBuilder();
                    ahrfVar2.getClass();
                    ahrh.c(ahqoVar.b(), ahrfVar2);
                    ahri ahriVar2 = (ahri) ahrj.a.createBuilder();
                    ahriVar2.getClass();
                    ahrk.c(5, ahriVar2);
                    ahrh.b(ahrk.a(ahriVar2), ahrfVar2);
                    String strC = ahqoVar.c();
                    if (strC == null) {
                        throw new IllegalStateException("ImageContentExtractor with null content type");
                    }
                    Uri uriA = ahqoVar.a();
                    if (uriA == null) {
                        throw new IllegalStateException("ImageContentExtractor with null content URI");
                    }
                    ahrh.d(ahsj.a(strC, uriA), ahrfVar2);
                    ahrgVarA = ahrh.a(ahrfVar2);
                    break;
                case 4:
                    ahsh ahshVarA4 = ahsi.a(ahqoVar);
                    if (ahshVarA4 != ahsh.e) {
                        Objects.toString(ahshVarA4);
                        throw new IllegalArgumentException("Using AudioContentExtractor on snippet type ".concat(String.valueOf(ahshVarA4)));
                    }
                    ahrf ahrfVar3 = (ahrf) ahrg.a.createBuilder();
                    ahrfVar3.getClass();
                    Long lValueOf = Long.valueOf(ahqoVar.d.e);
                    boolean z = lValueOf.longValue() > 0;
                    Boolean.valueOf(z).getClass();
                    if (true != z) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        long jLongValue = lValueOf.longValue();
                        ahri ahriVar3 = (ahri) ahrj.a.createBuilder();
                        ahriVar3.getClass();
                        String elapsedTime = DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(jLongValue));
                        elapsedTime.getClass();
                        ahrk.b(elapsedTime, ahriVar3);
                        ahrjVarB = ahrk.a(ahriVar3);
                    } else {
                        ahrjVarB = ahqoVar.b();
                    }
                    ahrh.c(ahrjVarB, ahrfVar3);
                    ahri ahriVar4 = (ahri) ahrj.a.createBuilder();
                    ahriVar4.getClass();
                    ahrk.c(6, ahriVar4);
                    ahrh.b(ahrk.a(ahriVar4), ahrfVar3);
                    ahru ahruVar2 = (ahru) ahrv.a.createBuilder();
                    ahruVar2.getClass();
                    ahrr ahrrVar = (ahrr) ahrs.a.createBuilder();
                    ahrrVar.getClass();
                    ahrt.b(3, ahrrVar);
                    ahrw.c(ahrt.a(ahrrVar), ahruVar2);
                    ahrh.d(ahrw.a(ahruVar2), ahrfVar3);
                    ahrgVarA = ahrh.a(ahrfVar3);
                    break;
                case 5:
                    ahsh ahshVarA5 = ahsi.a(ahqoVar);
                    if (ahshVarA5 != ahsh.f) {
                        Objects.toString(ahshVarA5);
                        throw new IllegalArgumentException("Using VideoContentExtractor on snippet type ".concat(String.valueOf(ahshVarA5)));
                    }
                    ahrf ahrfVar4 = (ahrf) ahrg.a.createBuilder();
                    ahrfVar4.getClass();
                    ahrh.c(ahqoVar.b(), ahrfVar4);
                    ahri ahriVar5 = (ahri) ahrj.a.createBuilder();
                    ahriVar5.getClass();
                    ahrk.c(8, ahriVar5);
                    ahrh.b(ahrk.a(ahriVar5), ahrfVar4);
                    String strC2 = ahqoVar.c();
                    if (strC2 == null) {
                        throw new IllegalStateException("VideoContentExtractor with null content type");
                    }
                    Uri uriA2 = ahqoVar.a();
                    if (uriA2 == null) {
                        throw new IllegalStateException("VideoContentExtractor with null content URI");
                    }
                    ahrh.d(ahsj.a(strC2, uriA2), ahrfVar4);
                    ahrgVarA = ahrh.a(ahrfVar4);
                    break;
                case 6:
                case 7:
                    ahrgVarA = ahsk.a(ahqoVar);
                    break;
                default:
                    throw new fctg();
            }
            ahse.b(ahrgVarA, ahrzVar);
            evvp evvpVar = ahqoVar.b;
            ahrzVar.copyOnWrite();
            ahsa ahsaVar = (ahsa) ahrzVar.instance;
            ahsaVar.g = evvpVar;
            ahsaVar.b |= 2;
            ahsaVarA = ahse.a(ahrzVar);
        }
        ahsaVarA.getClass();
        return new RepliedToDataAdapter(ahsaVarA);
    }
}
