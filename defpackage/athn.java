package defpackage;

import android.net.Uri;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.rcs.client.messaging.data.AutoValue_ContentType;
import com.google.android.rcs.client.messaging.data.ContentType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class athn implements athk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/ResizingStep");
    private final bxoq b;
    private final long c;
    private final String d;
    private final atjz e;
    private final febb f;
    private final fcsu g;
    private final aqvb h;
    private final atjr i;
    private final int j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public athn(bxoq bxoqVar, long j, int i, String str, atjz atjzVar, febb febbVar, fcsu fcsuVar, aqvb aqvbVar) {
        this.b = bxoqVar;
        this.c = j;
        this.j = i;
        this.d = str;
        this.e = atjzVar;
        this.f = febbVar;
        this.g = fcsuVar;
        this.h = aqvbVar;
        this.i = i == 1 ? atjr.d : atjr.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object b(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v16, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        athl athlVar;
        febb febbVar;
        Throwable th;
        febb febbVar2;
        if (fcxyVar instanceof athl) {
            athlVar = (athl) fcxyVar;
            int i = athlVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                athlVar.e = i - Integer.MIN_VALUE;
            } else {
                athlVar = new athl(this, fcxyVar);
            }
        }
        athl athlVar2 = athlVar;
        Object obj = athlVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = athlVar2.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (le.z(String.valueOf(atiiVar.b))) {
                    febbVar = this.f;
                    athlVar2.a = athaVar;
                    athlVar2.f = atiiVar;
                    athlVar2.b = febbVar;
                    athlVar2.e = 1;
                    if (febbVar.g(athlVar2) != fcylVar) {
                    }
                } else {
                    bxoq bxoqVar = this.b;
                    athh athhVar = athaVar.b;
                    Uri uri = atiiVar.a;
                    if (uri == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    ContentType contentType = atiiVar.b;
                    if (contentType == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    long j = this.c;
                    String str = this.d;
                    athlVar2.e = 3;
                    Object objB = bxoqVar.b(athhVar, uri, contentType, j, str, athlVar2);
                    if (objB != fcylVar) {
                        return objB;
                    }
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return obj;
                }
                febbVar2 = (febb) athlVar2.a;
                try {
                    fctl.b(obj);
                    bxnx bxnxVar = (bxnx) obj;
                    febbVar2.h();
                    return bxnxVar;
                } catch (Throwable th2) {
                    th = th2;
                    febbVar2.h();
                    throw th;
                }
            }
            Object obj2 = athlVar2.b;
            atiiVar = athlVar2.f;
            atha athaVar2 = (atha) athlVar2.a;
            fctl.b(obj);
            febbVar = obj2;
            athaVar = athaVar2;
            bxoq bxoqVar2 = this.b;
            athh athhVar2 = athaVar.b;
            Uri uri2 = atiiVar.a;
            if (uri2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ContentType contentType2 = atiiVar.b;
            if (contentType2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            long j2 = this.c;
            String str2 = this.d;
            athlVar2.a = febbVar;
            athlVar2.f = null;
            athlVar2.b = null;
            athlVar2.e = 2;
            Object objB2 = bxoqVar2.b(athhVar2, uri2, contentType2, j2, str2, athlVar2);
            if (objB2 != fcylVar) {
                febb febbVar3 = febbVar;
                obj = objB2;
                febbVar2 = febbVar3;
                bxnx bxnxVar2 = (bxnx) obj;
                febbVar2.h();
                return bxnxVar2;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
            febbVar2 = febbVar;
            febbVar2.h();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object g(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c1, code lost:
    
        if (r5 == r4) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        athm athmVar;
        ContentType contentType;
        int i;
        String str;
        Object objC;
        String str2;
        int i2;
        Object objA;
        bxnx bxnxVar;
        Uri uri;
        int iB;
        aubx aubxVar;
        athh athhVar;
        aubx aubxVar2;
        atjz atjzVar;
        aubx aubxVar3;
        atii atiiVar2;
        Uri uri2;
        ContentType contentType2;
        atha athaVar2 = athaVar;
        atii atiiVar3 = atiiVar;
        if (fcxyVar instanceof athm) {
            athmVar = (athm) fcxyVar;
            int i3 = athmVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                athmVar.e = i3 - Integer.MIN_VALUE;
            } else {
                athmVar = new athm(this, fcxyVar);
            }
        }
        athm athmVar2 = athmVar;
        Object obj = athmVar2.c;
        Object obj2 = fcyl.a;
        int i4 = athmVar2.e;
        if (i4 == 0) {
            fctl.b(obj);
            Uri uri3 = atiiVar3.a;
            if (uri3 == null || (contentType = atiiVar3.b) == null) {
                throw new IllegalArgumentException("Invalid input in ResizingStep");
            }
            if (this.j == 1) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                athh athhVar2 = athaVar2.b;
                ekrdVar.X(coie.j, athhVar2);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/ResizingStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 53, "ResizingStep.kt")).q("Creating thumbnail.");
                bxoq bxoqVar = this.b;
                long j = this.c;
                athmVar2.a = athaVar2;
                athmVar2.b = atiiVar3;
                athmVar2.e = 1;
                str2 = "ResizingStep.kt";
                i2 = 3;
                objA = bxoqVar.a(athhVar2, uri3, contentType, j, athmVar2);
            } else {
                i = 3;
                str = "ResizingStep.kt";
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrdVar2.X(coie.j, athaVar2.b);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/ResizingStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 87, str)).q("Resizing file.");
                athmVar2.a = athaVar2;
                athmVar2.b = atiiVar3;
                athmVar2.e = 2;
                objC = c(athaVar2, atiiVar3, athmVar2);
                if (objC != obj2) {
                    bxnxVar = (bxnx) objC;
                    athaVar2.e.k = bxnxVar;
                    String str3 = bxnxVar.d;
                    str3.getClass();
                    uri = Uri.parse(str3);
                    iB = bxnw.b(bxnxVar.c);
                    if (iB != 0) {
                        aubxVar = bxnxVar.e;
                        if (aubxVar == null) {
                        }
                        aubxVar.getClass();
                        ContentType contentTypeE = auby.e(aubxVar);
                        ekrw ekrwVarH3 = a.h();
                        ekrwVarH3.X(eksq.a, "BugleFileTransfer");
                        ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                        athhVar = athaVar2.b;
                        ekrdVar3.X(coie.j, athhVar);
                        ekrd ekrdVar4 = (ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/ResizingStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 97, str);
                        aubxVar2 = bxnxVar.e;
                        if (aubxVar2 == null) {
                        }
                        ekrdVar4.D("Original content type: %s. Converted to %s", aubxVar2, contentTypeE);
                        atjzVar = this.e;
                        aubxVar3 = bxnxVar.e;
                        if (aubxVar3 == null) {
                        }
                        aubxVar3.getClass();
                        athmVar2.a = atiiVar3;
                        athmVar2.b = uri;
                        athmVar2.f = (AutoValue_ContentType) contentTypeE;
                        athmVar2.e = i;
                        if (atjzVar.o(athhVar, uri, aubxVar3, athmVar2) != obj2) {
                        }
                    }
                    return atik.a;
                }
            }
            return obj2;
        }
        if (i4 == 1) {
            atii atiiVar4 = (atii) athmVar2.b;
            atha athaVar3 = (atha) athmVar2.a;
            fctl.b(obj);
            atiiVar3 = atiiVar4;
            athaVar2 = athaVar3;
            objA = obj;
            i2 = 3;
            str2 = "ResizingStep.kt";
            bxnx bxnxVar2 = (bxnx) objA;
            int iB2 = bxnw.b(bxnxVar2.c);
            if (iB2 != 0 && iB2 == i2) {
                aubx aubxVar4 = bxnxVar2.e;
                if (aubxVar4 == null) {
                    aubxVar4 = aubx.a;
                }
                aubxVar4.getClass();
                ContentType contentTypeE2 = auby.e(aubxVar4);
                ekrw ekrwVarH4 = a.h();
                ekrwVarH4.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar5 = (ekrd) ekrwVarH4;
                ekrdVar5.X(coie.j, athaVar2.b);
                ekrd ekrdVar6 = (ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/ResizingStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 67, str2);
                aubx aubxVar5 = bxnxVar2.e;
                if (aubxVar5 == null) {
                    aubxVar5 = aubx.a;
                }
                ekrdVar6.D("Original content type: %s. Converted to %s", aubxVar5, contentTypeE2);
                return this.h.a() ? new atii(null, contentTypeE2, null, null, null, bxnxVar2.f, null, null, null, null, atiiVar3.k, null, 3037) : new atii(null, contentTypeE2, null, null, null, bxnxVar2.f, null, null, null, null, null, null, 4061);
            }
            return atik.a;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AutoValue_ContentType autoValue_ContentType = athmVar2.f;
            Uri uri4 = (Uri) athmVar2.b;
            atiiVar2 = (atii) athmVar2.a;
            fctl.b(obj);
            contentType2 = autoValue_ContentType;
            uri2 = uri4;
            return !this.h.a() ? new atii(uri2, contentType2, null, null, null, null, null, null, null, null, atiiVar2.k, null, 3068) : new atii(uri2, contentType2, null, null, null, null, null, null, null, null, null, null, 4092);
        }
        atii atiiVar5 = (atii) athmVar2.b;
        atha athaVar4 = (atha) athmVar2.a;
        fctl.b(obj);
        atiiVar3 = atiiVar5;
        athaVar2 = athaVar4;
        objC = obj;
        i = 3;
        str = "ResizingStep.kt";
        bxnxVar = (bxnx) objC;
        athaVar2.e.k = bxnxVar;
        String str32 = bxnxVar.d;
        str32.getClass();
        uri = Uri.parse(str32);
        iB = bxnw.b(bxnxVar.c);
        if (iB != 0 && iB == i) {
            aubxVar = bxnxVar.e;
            if (aubxVar == null) {
                aubxVar = aubx.a;
            }
            aubxVar.getClass();
            ContentType contentTypeE3 = auby.e(aubxVar);
            ekrw ekrwVarH32 = a.h();
            ekrwVarH32.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar32 = (ekrd) ekrwVarH32;
            athhVar = athaVar2.b;
            ekrdVar32.X(coie.j, athhVar);
            ekrd ekrdVar42 = (ekrd) ekrdVar32.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/ResizingStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 97, str);
            aubxVar2 = bxnxVar.e;
            if (aubxVar2 == null) {
                aubxVar2 = aubx.a;
            }
            ekrdVar42.D("Original content type: %s. Converted to %s", aubxVar2, contentTypeE3);
            atjzVar = this.e;
            aubxVar3 = bxnxVar.e;
            if (aubxVar3 == null) {
                aubxVar3 = aubx.a;
            }
            aubxVar3.getClass();
            athmVar2.a = atiiVar3;
            athmVar2.b = uri;
            athmVar2.f = (AutoValue_ContentType) contentTypeE3;
            athmVar2.e = i;
            if (atjzVar.o(athhVar, uri, aubxVar3, athmVar2) != obj2) {
                atiiVar2 = atiiVar3;
                uri2 = uri;
                contentType2 = contentTypeE3;
                if (!this.h.a()) {
                }
            }
            return obj2;
        }
        return atik.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final boolean j() {
        return ((aqzw) this.g.b()).a() && this.j == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean k() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean l() {
        return false;
    }
}
