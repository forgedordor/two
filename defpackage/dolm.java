package defpackage;

import android.net.Uri;
import android.util.Size;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dolm implements dluz {
    public static final Duration a;
    public static final Size b;
    private static final ekrg d;
    public final domi c;
    private final eony e;
    private final fcsu f;
    private final fctc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Duration duration = Duration.ZERO;
        duration.getClass();
        a = duration;
        b = new Size(0, 0);
        d = ekrg.c("com/google/android/libraries/compose/media/local/resolver/LocalMediaResolver");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dolm(domi domiVar, eony eonyVar, fcsu fcsuVar, final fcsu fcsuVar2) {
        domiVar.getClass();
        eonyVar.getClass();
        fcsuVar2.getClass();
        this.c = domiVar;
        this.e = eonyVar;
        this.f = fcsuVar;
        this.g = fctd.a(new fdae() { // from class: dole
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Duration duration = dolm.a;
                Object objB = fcsuVar2.b();
                objB.getClass();
                Optional optional = (Optional) objB;
                return (dluu) (optional.isPresent() ? optional.get() : new dluu(null));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object d(dolm dolmVar, dlvd dlvdVar, Uri uri, doig doigVar, dltc dltcVar, boolean z, fcxy fcxyVar) {
        doig doigVarA;
        if (doigVar == null) {
            String strE = dlvdVar.e();
            doigVarA = strE != null ? dohx.a(strE) : null;
        } else {
            doigVarA = doigVar;
        }
        if (doigVarA != null) {
            dogj dogjVarA = dogi.a(doigVarA, dolmVar.f().d);
            if (dogjVarA == null) {
                ((ekrd) d.i().h("com/google/android/libraries/compose/media/local/resolver/LocalMediaResolver", "fromCursor$suspendImpl", 70, "LocalMediaResolver.kt")).D("Cannot resolve format from %s (parameter) and %s (cursor), falling back to image", doigVar, dlvdVar.e());
                dogjVarA = dohm.b;
            }
            return dolmVar.c(dogjVarA, uri, dlvdVar.d(), dlvdVar.c(), dltcVar, new dolg(dolmVar, dlvdVar, uri, z, null), new dolh(dolmVar, dlvdVar, uri, z, null), new doli(dolmVar, dlvdVar, uri, z, null), fcxyVar);
        }
        throw new IllegalArgumentException("Media type was unspecified and not found in Cursor metadata (" + dlvdVar.e() + ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object e(dolm dolmVar, dogj dogjVar, Uri uri, Long l, Instant instant, dltc dltcVar, fcxy fcxyVar) {
        return dolmVar.c(dogjVar, uri, l, instant, dltcVar, new dolj(dolmVar, uri, null), new dolk(dolmVar, uri, null), new doll(dolmVar, uri, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dluu f() {
        return (dluu) this.g.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object g(Uri uri, fcxy fcxyVar) {
        ((ekrd) d.j().h("com/google/android/libraries/compose/media/local/resolver/LocalMediaResolver", "getSizeBytesWhenMissing", 290, "LocalMediaResolver.kt")).t("Missing size bytes, falling back to input stream %b", Boolean.valueOf(f().b));
        return f().b ? ((dncg) this.f.b()).a(uri, fcxyVar) : new Long(0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dluz
    public final Object a(dlvd dlvdVar, Uri uri, doig doigVar, dltc dltcVar, boolean z, fcxy fcxyVar) {
        return d(this, dlvdVar, uri, doigVar, dltcVar, z, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dluz
    public final Object b(dogj dogjVar, Uri uri, dltc dltcVar, fcxy fcxyVar) {
        return e(this, dogjVar, uri, null, null, dltcVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dogj dogjVar, Uri uri, Long l, Instant instant, dltc dltcVar, fdap fdapVar, fdap fdapVar2, fdap fdapVar3, fcxy fcxyVar) throws Throwable {
        dolf dolfVar;
        dome domeVar;
        Instant instant2;
        dltc dltcVar2;
        dome domeVar2;
        dogg doggVar;
        String str;
        long jLongValue;
        dltc dltcVar3;
        String str2;
        dogg doggVar2;
        domf domfVar;
        Instant instant3;
        dltc dltcVar4;
        domf domfVar2;
        String str3;
        dohm dohmVar;
        int i;
        int i2;
        dohm dohmVar2;
        long jLongValue2;
        dltc dltcVar5;
        String str4;
        int i3;
        int i4;
        domg domgVar;
        Instant instant4;
        dltc dltcVar6;
        domg domgVar2;
        String str5;
        dojm dojmVar;
        int i5;
        int i6;
        dojm dojmVar2;
        long jLongValue3;
        dltc dltcVar7;
        String str6;
        int i7;
        int i8;
        dogj dogjVar2 = dogjVar;
        Uri uri2 = uri;
        Long l2 = l;
        Instant instantA = instant;
        dltc dltcVar8 = dltcVar;
        if (fcxyVar instanceof dolf) {
            dolfVar = (dolf) fcxyVar;
            int i9 = dolfVar.j;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                dolfVar.j = i9 - Integer.MIN_VALUE;
            } else {
                dolfVar = new dolf(this, fcxyVar);
            }
        }
        Object objInvoke = dolfVar.h;
        Object obj = fcyl.a;
        switch (dolfVar.j) {
            case 0:
                fctl.b(objInvoke);
                if (dogjVar2 instanceof dogg) {
                    if (!f().c) {
                        throw new IllegalStateException(a.h(dogjVar2, "Resolution for audio format ", " not enabled."));
                    }
                    dolfVar.a = dogjVar2;
                    dolfVar.b = uri2;
                    dolfVar.c = l2;
                    dolfVar.d = instantA;
                    dolfVar.e = dltcVar8;
                    dolfVar.j = 1;
                    objInvoke = fdapVar.invoke(dolfVar);
                    if (objInvoke != obj) {
                        domeVar = (dome) objInvoke;
                        dogg doggVar3 = (dogg) dogjVar2;
                        String string = uri2.toString();
                        string.getClass();
                        if (l2 == null) {
                            jLongValue = l2.longValue();
                            dltcVar3 = dltcVar8;
                            str2 = string;
                            doggVar2 = doggVar3;
                            if (instantA == null && (instantA = domeVar.a) == null) {
                                instantA = this.e.a();
                                instantA.getClass();
                            }
                            Duration duration = domeVar.b;
                            dqbw dqbwVar = dqbw.a;
                            dqbwVar.getClass();
                            return new dojp(doggVar2, str2, null, null, jLongValue, instantA, dltcVar3, duration, dqbwVar, 12);
                        }
                        dolfVar.a = instantA;
                        dolfVar.b = dltcVar8;
                        dolfVar.c = domeVar;
                        dolfVar.d = doggVar3;
                        dolfVar.e = string;
                        dolfVar.j = 2;
                        Object objG = g(uri2, dolfVar);
                        if (objG != obj) {
                            dltc dltcVar9 = dltcVar8;
                            instant2 = instantA;
                            dltcVar2 = dltcVar9;
                            domeVar2 = domeVar;
                            objInvoke = objG;
                            doggVar = doggVar3;
                            str = string;
                            str2 = str;
                            doggVar2 = doggVar;
                            dltcVar3 = dltcVar2;
                            instantA = instant2;
                            jLongValue = ((Number) objInvoke).longValue();
                            domeVar = domeVar2;
                            if (instantA == null) {
                                instantA = this.e.a();
                                instantA.getClass();
                            }
                            Duration duration2 = domeVar.b;
                            dqbw dqbwVar2 = dqbw.a;
                            dqbwVar2.getClass();
                            return new dojp(doggVar2, str2, null, null, jLongValue, instantA, dltcVar3, duration2, dqbwVar2, 12);
                        }
                    }
                } else if (dogjVar2 instanceof dohm) {
                    dolfVar.a = dogjVar2;
                    dolfVar.b = uri2;
                    dolfVar.c = l2;
                    dolfVar.d = instantA;
                    dolfVar.e = dltcVar8;
                    dolfVar.j = 3;
                    objInvoke = fdapVar2.invoke(dolfVar);
                    if (objInvoke != obj) {
                        domfVar = (domf) objInvoke;
                        dohm dohmVar3 = (dohm) dogjVar2;
                        String string2 = uri2.toString();
                        string2.getClass();
                        Size size = domfVar.b;
                        int width = size.getWidth();
                        int height = size.getHeight();
                        if (l2 == null) {
                            dohmVar2 = dohmVar3;
                            jLongValue2 = l2.longValue();
                            dltcVar5 = dltcVar8;
                            str4 = string2;
                            i3 = height;
                            i4 = width;
                            if (instantA == null && (instantA = domfVar.a) == null) {
                                instantA = this.e.a();
                                instantA.getClass();
                            }
                            return new dojr(dohmVar2, str4, null, null, i4, i3, jLongValue2, instantA, dltcVar5, 12);
                        }
                        dolfVar.a = instantA;
                        dolfVar.b = dltcVar8;
                        dolfVar.c = domfVar;
                        dolfVar.d = dohmVar3;
                        dolfVar.e = string2;
                        dolfVar.f = width;
                        dolfVar.g = height;
                        dolfVar.j = 4;
                        Object objG2 = g(uri2, dolfVar);
                        if (objG2 != obj) {
                            instant3 = instantA;
                            dltcVar4 = dltcVar8;
                            domfVar2 = domfVar;
                            str3 = string2;
                            dohmVar = dohmVar3;
                            objInvoke = objG2;
                            i = height;
                            i2 = width;
                            long jLongValue4 = ((Number) objInvoke).longValue();
                            i3 = i;
                            i4 = i2;
                            str4 = str3;
                            dohmVar2 = dohmVar;
                            domfVar = domfVar2;
                            instantA = instant3;
                            dltcVar5 = dltcVar4;
                            jLongValue2 = jLongValue4;
                            if (instantA == null) {
                                instantA = this.e.a();
                                instantA.getClass();
                            }
                            return new dojr(dohmVar2, str4, null, null, i4, i3, jLongValue2, instantA, dltcVar5, 12);
                        }
                    }
                } else {
                    if (!(dogjVar2 instanceof dojm)) {
                        Objects.toString(dogjVar2);
                        throw new IllegalStateException("Invalid media format ".concat(String.valueOf(dogjVar2)));
                    }
                    dolfVar.a = dogjVar2;
                    dolfVar.b = uri2;
                    dolfVar.c = l2;
                    dolfVar.d = instantA;
                    dolfVar.e = dltcVar8;
                    dolfVar.j = 5;
                    objInvoke = fdapVar3.invoke(dolfVar);
                    if (objInvoke != obj) {
                        domgVar = (domg) objInvoke;
                        dojm dojmVar3 = (dojm) dogjVar2;
                        String string3 = uri2.toString();
                        string3.getClass();
                        Size size2 = domgVar.b;
                        int width2 = size2.getWidth();
                        int height2 = size2.getHeight();
                        if (l2 == null) {
                            dojmVar2 = dojmVar3;
                            jLongValue3 = l2.longValue();
                            dltcVar7 = dltcVar8;
                            str6 = string3;
                            i7 = height2;
                            i8 = width2;
                            if (instantA == null && (instantA = domgVar.a) == null) {
                                instantA = this.e.a();
                                instantA.getClass();
                            }
                            return new doju(dojmVar2, str6, null, null, i8, i7, jLongValue3, instantA, dltcVar7, domgVar.c, 12);
                        }
                        dolfVar.a = instantA;
                        dolfVar.b = dltcVar8;
                        dolfVar.c = domgVar;
                        dolfVar.d = dojmVar3;
                        dolfVar.e = string3;
                        dolfVar.f = width2;
                        dolfVar.g = height2;
                        dolfVar.j = 6;
                        Object objG3 = g(uri2, dolfVar);
                        if (objG3 != obj) {
                            instant4 = instantA;
                            dltcVar6 = dltcVar8;
                            domgVar2 = domgVar;
                            str5 = string3;
                            dojmVar = dojmVar3;
                            objInvoke = objG3;
                            i5 = height2;
                            i6 = width2;
                            long jLongValue5 = ((Number) objInvoke).longValue();
                            i7 = i5;
                            i8 = i6;
                            str6 = str5;
                            dojmVar2 = dojmVar;
                            domgVar = domgVar2;
                            instantA = instant4;
                            dltcVar7 = dltcVar6;
                            jLongValue3 = jLongValue5;
                            if (instantA == null) {
                                instantA = this.e.a();
                                instantA.getClass();
                            }
                            return new doju(dojmVar2, str6, null, null, i8, i7, jLongValue3, instantA, dltcVar7, domgVar.c, 12);
                        }
                    }
                }
                return obj;
            case 1:
                dltc dltcVar10 = (dltc) dolfVar.e;
                Instant instant5 = (Instant) dolfVar.d;
                l2 = (Long) dolfVar.c;
                Uri uri3 = (Uri) dolfVar.b;
                dogj dogjVar3 = (dogj) dolfVar.a;
                fctl.b(objInvoke);
                dltcVar8 = dltcVar10;
                dogjVar2 = dogjVar3;
                instantA = instant5;
                uri2 = uri3;
                domeVar = (dome) objInvoke;
                dogg doggVar32 = (dogg) dogjVar2;
                String string4 = uri2.toString();
                string4.getClass();
                if (l2 == null) {
                }
                break;
            case 2:
                str = (String) dolfVar.e;
                doggVar = (dogg) dolfVar.d;
                domeVar2 = (dome) dolfVar.c;
                dltcVar2 = (dltc) dolfVar.b;
                instant2 = (Instant) dolfVar.a;
                fctl.b(objInvoke);
                str2 = str;
                doggVar2 = doggVar;
                dltcVar3 = dltcVar2;
                instantA = instant2;
                jLongValue = ((Number) objInvoke).longValue();
                domeVar = domeVar2;
                if (instantA == null) {
                }
                Duration duration22 = domeVar.b;
                dqbw dqbwVar22 = dqbw.a;
                dqbwVar22.getClass();
                return new dojp(doggVar2, str2, null, null, jLongValue, instantA, dltcVar3, duration22, dqbwVar22, 12);
            case 3:
                dltc dltcVar11 = (dltc) dolfVar.e;
                Instant instant6 = (Instant) dolfVar.d;
                l2 = (Long) dolfVar.c;
                Uri uri4 = (Uri) dolfVar.b;
                dogj dogjVar4 = (dogj) dolfVar.a;
                fctl.b(objInvoke);
                dltcVar8 = dltcVar11;
                dogjVar2 = dogjVar4;
                instantA = instant6;
                uri2 = uri4;
                domfVar = (domf) objInvoke;
                dohm dohmVar32 = (dohm) dogjVar2;
                String string22 = uri2.toString();
                string22.getClass();
                Size size3 = domfVar.b;
                int width3 = size3.getWidth();
                int height3 = size3.getHeight();
                if (l2 == null) {
                }
                break;
            case 4:
                i = dolfVar.g;
                i2 = dolfVar.f;
                str3 = (String) dolfVar.e;
                dohmVar = (dohm) dolfVar.d;
                domfVar2 = (domf) dolfVar.c;
                dltcVar4 = (dltc) dolfVar.b;
                instant3 = (Instant) dolfVar.a;
                fctl.b(objInvoke);
                long jLongValue42 = ((Number) objInvoke).longValue();
                i3 = i;
                i4 = i2;
                str4 = str3;
                dohmVar2 = dohmVar;
                domfVar = domfVar2;
                instantA = instant3;
                dltcVar5 = dltcVar4;
                jLongValue2 = jLongValue42;
                if (instantA == null) {
                }
                return new dojr(dohmVar2, str4, null, null, i4, i3, jLongValue2, instantA, dltcVar5, 12);
            case 5:
                dltc dltcVar12 = (dltc) dolfVar.e;
                Instant instant7 = (Instant) dolfVar.d;
                l2 = (Long) dolfVar.c;
                Uri uri5 = (Uri) dolfVar.b;
                dogj dogjVar5 = (dogj) dolfVar.a;
                fctl.b(objInvoke);
                dltcVar8 = dltcVar12;
                dogjVar2 = dogjVar5;
                instantA = instant7;
                uri2 = uri5;
                domgVar = (domg) objInvoke;
                dojm dojmVar32 = (dojm) dogjVar2;
                String string32 = uri2.toString();
                string32.getClass();
                Size size22 = domgVar.b;
                int width22 = size22.getWidth();
                int height22 = size22.getHeight();
                if (l2 == null) {
                }
                break;
            case 6:
                i5 = dolfVar.g;
                i6 = dolfVar.f;
                str5 = (String) dolfVar.e;
                dojmVar = (dojm) dolfVar.d;
                domgVar2 = (domg) dolfVar.c;
                dltcVar6 = (dltc) dolfVar.b;
                instant4 = (Instant) dolfVar.a;
                fctl.b(objInvoke);
                long jLongValue52 = ((Number) objInvoke).longValue();
                i7 = i5;
                i8 = i6;
                str6 = str5;
                dojmVar2 = dojmVar;
                domgVar = domgVar2;
                instantA = instant4;
                dltcVar7 = dltcVar6;
                jLongValue3 = jLongValue52;
                if (instantA == null) {
                }
                return new doju(dojmVar2, str6, null, null, i8, i7, jLongValue3, instantA, dltcVar7, domgVar.c, 12);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
