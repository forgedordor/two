package defpackage;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import j$.time.Instant;
import j$.util.Optional;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlus {
    private static final ekrg a = ekrg.c("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver");
    private final dlvl b;
    private final eony c;
    private final eygg d;
    private final eygg e;
    private final fcsu f;
    private final fctc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlus(dlvl dlvlVar, eony eonyVar, eygg eyggVar, eygg eyggVar2, fcsu fcsuVar, final fcsu fcsuVar2) {
        dlvlVar.getClass();
        eonyVar.getClass();
        eyggVar.getClass();
        eyggVar2.getClass();
        fcsuVar2.getClass();
        this.b = dlvlVar;
        this.c = eonyVar;
        this.d = eyggVar;
        this.e = eyggVar2;
        this.f = fcsuVar;
        this.g = fctd.a(new fdae() { // from class: dlun
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Object objB = fcsuVar2.b();
                objB.getClass();
                Optional optional = (Optional) objB;
                return (dluu) (optional.isPresent() ? optional.get() : new dluu(null));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dluu d() {
        return (dluu) this.g.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dluz e(doig doigVar) {
        doif doifVar = doigVar.b;
        if (fdbq.f(doifVar, doia.a) && !d().c) {
            return null;
        }
        dluz dluzVar = (dluz) ((Map) this.d.b()).get(doigVar);
        return dluzVar == null ? (dluz) ((Map) this.e.b()).get(doifVar) : dluzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final doig f(Uri uri, String str, fdae fdaeVar) {
        doig doigVarA;
        if (str != null && (doigVarA = dohx.a(str)) != null) {
            return doigVarA;
        }
        doig doigVar = (doig) fdaeVar.invoke();
        if (doigVar != null) {
            return doigVar;
        }
        String string = uri.toString();
        string.getClass();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(string);
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
        if (mimeTypeFromExtension != null) {
            return dohx.a(mimeTypeFromExtension);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dlvd dlvdVar, Uri uri, dltc dltcVar, boolean z, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        dluo dluoVar;
        String string;
        dlvd dlvdVar2;
        long jLongValue;
        doig doigVar;
        dltc dltcVar2;
        dltc dltcVar3;
        String str;
        doig doigVar2;
        dltc dltcVar4;
        String strC;
        Instant instantC;
        if (fcxyVar instanceof dluo) {
            dluoVar = (dluo) fcxyVar;
            int i = dluoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dluoVar.d = i - Integer.MIN_VALUE;
            } else {
                dluoVar = new dluo(this, fcxyVar);
            }
        }
        dluo dluoVar2 = dluoVar;
        Object objA = dluoVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dluoVar2.d;
        if (i2 == 0) {
            fctl.b(objA);
            String strE = dlvdVar.e();
            doig doigVarF = f(uri, strE, fdaeVar);
            doig doigVar3 = (doig) fdaeVar.invoke();
            if (!fdbq.f(doigVarF, doigVar3)) {
                ((ekrd) a.j().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromCursor", 105, "AttachmentResolver.kt")).I("Decoded media type %s different from hint, with cursor %s and hinted %s", doigVarF, strE, doigVar3);
            }
            if (doigVarF == null) {
                throw new IllegalArgumentException("Unable to establish media type for " + uri + " (" + dltcVar + ") - " + strE);
            }
            dluz dluzVarE = e(doigVarF);
            if (dluzVarE != null) {
                dluoVar2.d = 1;
                Object objA2 = dluzVarE.a(dlvdVar, uri, doigVarF, dltcVar, z, dluoVar2);
                if (objA2 != fcylVar) {
                    return objA2;
                }
            } else {
                ekrg ekrgVar = a;
                ((ekrd) ekrgVar.j().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromCursor", 123, "AttachmentResolver.kt")).t("No resolver for %s when decoding from cursor, falling back to LocalFile", doigVarF.b);
                string = uri.toString();
                string.getClass();
                Long lD = dlvdVar.d();
                if (lD != null) {
                    jLongValue = lD.longValue();
                    dlvdVar2 = dlvdVar;
                    str = string;
                    doigVar2 = doigVarF;
                    dltcVar4 = dltcVar;
                    long j = jLongValue;
                    strC = dngj.c(dlvdVar2.b, "_display_name");
                    if (strC == null) {
                        ((ekrd) dlvd.a.j().h("com/google/android/libraries/compose/attachments/resolver/MetadataCursor", "displayName", 62, "MetadataCursor.kt")).q("Unable to obtain display name from Content Resolver");
                    }
                    instantC = dlvdVar2.c();
                    if (instantC == null) {
                        instantC = this.c.a();
                        instantC.getClass();
                    }
                    return new dlto(doigVar2, str, j, strC, instantC, dltcVar4);
                }
                if (!d().b) {
                    dlvdVar2 = dlvdVar;
                    ekrd ekrdVar = (ekrd) ekrgVar.i();
                    Objects.toString(uri);
                    ((ekrd) ekrdVar.g(new Throwable("Couldn't obtain size in bytes for ".concat(String.valueOf(uri)))).h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromCursor", 142, "AttachmentResolver.kt")).q("Falling back to 0 byte size");
                    jLongValue = 0;
                    doigVar = doigVarF;
                    dltcVar2 = dltcVar;
                    doig doigVar4 = doigVar;
                    str = string;
                    doigVar2 = doigVar4;
                    dltcVar4 = dltcVar2;
                    long j2 = jLongValue;
                    strC = dngj.c(dlvdVar2.b, "_display_name");
                    if (strC == null) {
                    }
                    instantC = dlvdVar2.c();
                    if (instantC == null) {
                    }
                    return new dlto(doigVar2, str, j2, strC, instantC, dltcVar4);
                }
                ekrd ekrdVar2 = (ekrd) ekrgVar.i();
                Objects.toString(uri);
                ((ekrd) ekrdVar2.g(new Throwable("Couldn't obtain size in bytes for ".concat(String.valueOf(uri)))).h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromCursor", 136, "AttachmentResolver.kt")).q("Falling back to input stream length");
                dncg dncgVar = (dncg) this.f.b();
                dlvdVar2 = dlvdVar;
                dluoVar2.e = dlvdVar2;
                dluoVar2.a = dltcVar;
                dluoVar2.f = doigVarF;
                dluoVar2.g = string;
                dluoVar2.d = 2;
                objA = dncgVar.a(uri, dluoVar2);
                if (objA != fcylVar) {
                    doigVar = doigVarF;
                    dltcVar3 = dltcVar;
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objA);
            return objA;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        string = dluoVar2.g;
        doigVar = dluoVar2.f;
        Object obj = dluoVar2.a;
        dlvd dlvdVar3 = dluoVar2.e;
        fctl.b(objA);
        dlvdVar2 = dlvdVar3;
        dltcVar3 = obj;
        jLongValue = ((Number) objA).longValue();
        dltcVar2 = dltcVar3;
        doig doigVar42 = doigVar;
        str = string;
        doigVar2 = doigVar42;
        dltcVar4 = dltcVar2;
        long j22 = jLongValue;
        strC = dngj.c(dlvdVar2.b, "_display_name");
        if (strC == null) {
        }
        instantC = dlvdVar2.c();
        if (instantC == null) {
        }
        return new dlto(doigVar2, str, j22, strC, instantC, dltcVar4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        if (r3 != r5) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Uri uri, dltc dltcVar, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        dlup dlupVar;
        doig doigVarF;
        long jLongValue;
        String str;
        String str2;
        dltc dltcVar2 = dltcVar;
        if (fcxyVar instanceof dlup) {
            dlupVar = (dlup) fcxyVar;
            int i = dlupVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlupVar.d = i - Integer.MIN_VALUE;
            } else {
                dlupVar = new dlup(this, fcxyVar);
            }
        }
        Object objA = dlupVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlupVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            doigVarF = f(uri, null, fdaeVar);
            if (doigVarF == null) {
                ((ekrd) a.j().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromMetadata", 160, "AttachmentResolver.kt")).t("Unable to resolve media type for %s, returning null", uri);
                return null;
            }
            dluz dluzVarE = e(doigVarF);
            if (dluzVarE != null) {
                dogj dogjVarA = dogi.a(doigVarF, d().d);
                if (dogjVarA == null) {
                    ((ekrd) a.i().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromMetadata", 175, "AttachmentResolver.kt")).t("Cannot resolve format from %s (parameter), falling back to image", doigVarF);
                    dogjVarA = dohm.b;
                }
                dlupVar.d = 1;
                objA = dluzVarE.b(dogjVarA, uri, dltcVar2, dlupVar);
            } else {
                ekrg ekrgVar = a;
                ((ekrd) ekrgVar.j().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromMetadata", 182, "AttachmentResolver.kt")).t("No resolver for %s when decoding from URI, falling back to LocalFile", doigVarF.b);
                String string = uri.toString();
                string.getClass();
                if (d().b) {
                    ((ekrd) ekrgVar.h().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromMetadata", 188, "AttachmentResolver.kt")).q("Falling back to input stream length for file size");
                    dncg dncgVar = (dncg) this.f.b();
                    dlupVar.a = dltcVar2;
                    dlupVar.e = doigVarF;
                    dlupVar.f = string;
                    dlupVar.d = 2;
                    objA = dncgVar.a(uri, dlupVar);
                    if (objA != fcylVar) {
                        str2 = string;
                        jLongValue = ((Number) objA).longValue();
                        str = str2;
                    }
                } else {
                    ((ekrd) ekrgVar.h().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "decodeFromMetadata", 191, "AttachmentResolver.kt")).q("Falling back to 0 for file size");
                    jLongValue = 0;
                    str = string;
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objA);
            return (dltd) objA;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = dlupVar.f;
        doig doigVar = dlupVar.e;
        Object obj = dlupVar.a;
        fctl.b(objA);
        doigVarF = doigVar;
        dltcVar2 = obj;
        jLongValue = ((Number) objA).longValue();
        str = str2;
        dltc dltcVar3 = dltcVar2;
        long j = jLongValue;
        doig doigVar2 = doigVarF;
        Instant instantA = this.c.a();
        instantA.getClass();
        return new dlto(doigVar2, str, j, null, instantA, dltcVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Uri uri, dltc dltcVar, boolean z, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        dluq dluqVar;
        dlvp dlvpVar;
        fdae fdaeVar2;
        dltc dltcVar2;
        Object obj;
        dltc dltcVar3;
        boolean z2;
        fdae fdaeVar3;
        dlvd dlvdVar;
        Throwable th;
        dlvd dlvdVar2;
        dltc dltcVar4;
        fdae fdaeVar4;
        Object obj2;
        boolean z3;
        dltd dltdVar;
        Object obj3;
        if (fcxyVar instanceof dluq) {
            dluqVar = (dluq) fcxyVar;
            int i = dluqVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                dluqVar.g = i - Integer.MIN_VALUE;
            } else {
                dluqVar = new dluq(this, fcxyVar);
            }
        }
        dluq dluqVar2 = dluqVar;
        Object objA = dluqVar2.e;
        Object obj4 = fcyl.a;
        int i2 = dluqVar2.g;
        if (i2 == 0) {
            fctl.b(objA);
            dluqVar2.a = uri;
            dluqVar2.b = dltcVar;
            dluqVar2.c = fdaeVar;
            dluqVar2.d = z;
            dluqVar2.g = 1;
            doig doigVar = (doig) fdaeVar.invoke();
            if (doigVar != null) {
                doif doifVar = doigVar.b;
                dlvu dlvuVar = dlvu.a;
                if (fdbq.f(doifVar, doia.a)) {
                    dlvpVar = dlvu.a;
                } else if (fdbq.f(doifVar, doid.a)) {
                    dlvpVar = dlvu.b;
                } else if (fdbq.f(doifVar, doie.a)) {
                    dlvpVar = dlvu.c;
                } else {
                    if (!(doifVar instanceof dohz)) {
                        throw new fctg();
                    }
                    dlvpVar = dlvu.d;
                }
                if (dlvpVar == null) {
                    dlvpVar = dlum.a;
                }
                objA = this.b.a(uri, dlvpVar, dluqVar2);
                obj = uri;
                dltcVar2 = dltcVar;
                fdaeVar2 = fdaeVar;
                if (objA != obj4) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return objA;
            }
            z3 = dluqVar2.d;
            dlvdVar2 = dluqVar2.h;
            Object obj5 = dluqVar2.c;
            Object obj6 = dluqVar2.b;
            Object obj7 = dluqVar2.a;
            try {
                fctl.b(objA);
                obj2 = obj7;
                fdaeVar4 = obj5;
                dltcVar4 = obj6;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(dlvdVar2, th);
                    throw th3;
                }
            }
            try {
                dltdVar = (dltd) objA;
                fczl.a(dlvdVar2, null);
                z2 = z3;
                fdaeVar3 = fdaeVar4;
                dltcVar3 = dltcVar4;
                obj3 = obj2;
                if (dltdVar != null) {
                    return dltdVar;
                }
                ekrg ekrgVar = a;
                ((ekrd) ekrgVar.h().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "resolve", 62, "AttachmentResolver.kt")).t("Could not obtain a cursor for %s", obj3);
                d();
                if (!z2) {
                    ((ekrd) ekrgVar.j().h("com/google/android/libraries/compose/attachments/resolver/AttachmentResolver", "resolve", 74, "AttachmentResolver.kt")).t("Returning null attachment: parseAttachmentForMetadata is false and no cursor found for %s", obj3);
                    return null;
                }
                dluqVar2.a = null;
                dluqVar2.b = null;
                dluqVar2.c = null;
                dluqVar2.h = null;
                dluqVar2.g = 3;
                Object objB = b((Uri) obj3, dltcVar3, fdaeVar3, dluqVar2);
                return objB == obj4 ? obj4 : objB;
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
        z = dluqVar2.d;
        Object obj8 = dluqVar2.c;
        Object obj9 = dluqVar2.b;
        Object obj10 = dluqVar2.a;
        fctl.b(objA);
        obj = obj10;
        dltcVar2 = obj9;
        fdaeVar2 = obj8;
        dltcVar3 = dltcVar2;
        z2 = z;
        fdaeVar3 = fdaeVar2;
        dlvd dlvdVar3 = (dlvd) objA;
        if (dlvdVar3 != null) {
            try {
                dluqVar2.a = obj;
                dluqVar2.b = dltcVar3;
                dluqVar2.c = fdaeVar3;
                dluqVar2.h = dlvdVar3;
                dluqVar2.d = z2;
                dluqVar2.g = 2;
                dlvdVar = dlvdVar3;
                try {
                    objA = a(dlvdVar, (Uri) obj, dltcVar3, z2, fdaeVar3, dluqVar2);
                    if (objA != obj4) {
                        dlvdVar2 = dlvdVar;
                        dltcVar4 = dltcVar3;
                        fdaeVar4 = fdaeVar3;
                        obj2 = obj;
                        z3 = z2;
                        dltdVar = (dltd) objA;
                        fczl.a(dlvdVar2, null);
                        z2 = z3;
                        fdaeVar3 = fdaeVar4;
                        dltcVar3 = dltcVar4;
                        obj3 = obj2;
                        if (dltdVar != null) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    dlvdVar2 = dlvdVar;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                dlvdVar = dlvdVar3;
            }
        } else {
            dltdVar = null;
            obj3 = obj;
            if (dltdVar != null) {
            }
        }
    }
}
