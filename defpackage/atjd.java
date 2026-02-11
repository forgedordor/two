package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.rcs.client.messaging.data.AutoValue_ContentType;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atjd implements athk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep");
    private final fcsu b;
    private final couz c;
    private final coir d;
    private final atjz e;
    private final coyz f;
    private final atnv g;
    private final fcsu h;
    private final coun i;
    private final febb j;
    private final aqzv k;
    private final aral l;
    private final cqmz m;
    private final aqvb n;
    private final fcsu o;
    private final arac p;
    private atir q;
    private final AtomicBoolean r = new AtomicBoolean(false);
    private final atjr s = atjr.g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atjd(fcsu fcsuVar, couz couzVar, coir coirVar, atjz atjzVar, coyz coyzVar, atnv atnvVar, fcsu fcsuVar2, coun counVar, febb febbVar, aqzv aqzvVar, aral aralVar, cqmz cqmzVar, aqvb aqvbVar, fcsu fcsuVar3, arac aracVar) {
        this.b = fcsuVar;
        this.c = couzVar;
        this.d = coirVar;
        this.e = atjzVar;
        this.f = coyzVar;
        this.g = atnvVar;
        this.h = fcsuVar2;
        this.i = counVar;
        this.j = febbVar;
        this.k = aqzvVar;
        this.l = aralVar;
        this.m = cqmzVar;
        this.n = aqvbVar;
        this.o = fcsuVar3;
        this.p = aracVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object b(fcxy fcxyVar) {
        this.r.set(true);
        Object objG = g(fcxyVar);
        return objG == fcyl.a ? objG : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(atii atiiVar, athh athhVar, long j, fcxy fcxyVar) throws Throwable {
        atiw atiwVar;
        if (fcxyVar instanceof atiw) {
            atiwVar = (atiw) fcxyVar;
            int i = atiwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atiwVar.d = i - Integer.MIN_VALUE;
            } else {
                atiwVar = new atiw(this, fcxyVar);
            }
        }
        Object obj = atiwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = atiwVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (atiiVar.l == null) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleFileTransfer");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "createEncryptedFileUploadInfo", 312, "UploadStep.kt")).q("Updating file transfer entry with encrypted file info");
                atjz atjzVar = this.e;
                Uri uri = atiiVar.a;
                uri.getClass();
                ContentType contentType = atiiVar.b;
                contentType.getClass();
                aubx aubxVarA = auby.a(contentType);
                atiwVar.e = atiiVar;
                atiwVar.a = j;
                atiwVar.d = 1;
                if (atjzVar.k(athhVar, uri, aubxVarA, atiwVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = atiwVar.a;
            atiiVar = atiwVar.e;
            fctl.b(obj);
        }
        String str = this.p.a() ? atiiVar.c : "encrypted_file";
        eksp ekspVar = cous.h;
        couc coucVar = new couc();
        coucVar.f(str);
        coucVar.e(atiiVar.a);
        coucVar.d(atiiVar.b);
        coucVar.g(j);
        evqs evqsVar = atiiVar.f;
        if (evqsVar != null) {
            coucVar.i(evqsVar);
            coucVar.h(atiiVar.g);
        }
        return coucVar.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(aubq aubqVar, athh athhVar, fcxy fcxyVar) throws Throwable {
        atix atixVar;
        if (fcxyVar instanceof atix) {
            atixVar = (atix) fcxyVar;
            int i = atixVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atixVar.c = i - Integer.MIN_VALUE;
            } else {
                atixVar = new atix(this, fcxyVar);
            }
        }
        Object objB = atixVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atixVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                eqcb eqcbVarA = ((ahkr) this.b.b()).a(aubqVar);
                atixVar.d = athhVar;
                atixVar.c = 1;
                objB = eqcbVarA.b(atixVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                athhVar = atixVar.d;
                fctl.b(objB);
            }
            return (evqs) objB;
        } catch (eqco unused) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarI;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "getAuthToken", 302, "UploadStep.kt")).q("Could not obtain auth token for upload.");
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(coyj coyjVar, MessageCoreData messageCoreData, athh athhVar, int i, atjp atjpVar, cous cousVar, fcxy fcxyVar) throws Throwable {
        atiy atiyVar;
        if (fcxyVar instanceof atiy) {
            atiyVar = (atiy) fcxyVar;
            int i2 = atiyVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                atiyVar.c = i2 - Integer.MIN_VALUE;
            } else {
                atiyVar = new atiy(this, fcxyVar);
            }
        }
        Object obj = atiyVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = atiyVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            atbq atbqVar = coyjVar.a;
            Optional optionalC = cousVar.c();
            optionalC.getClass();
            atjpVar.g = (ContentType) fdct.b(optionalC);
            atnv atnvVar = this.g;
            atjpVar.l = atbqVar.j(i, atnvVar.a(atbqVar));
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.b, messageCoreData != null ? messageCoreData.C() : null);
            ekrdVar.X(cqnc.f, messageCoreData != null ? messageCoreData.F() : null);
            ekrdVar.X(coie.j, athhVar);
            ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "handleFailure", 427, "UploadStep.kt");
            atbd atbdVar = (atbd) atbqVar;
            ekrdVar2.J("Full file upload failed. HTTP response code: %s, reason: %s, detailed error message: %s, attempt count: %s.", new Integer(atbdVar.b), atbdVar.a, atbqVar.k(), new Integer(i));
            if (messageCoreData != null) {
                if (((aqzs) this.o.b()).a()) {
                    this.f.a(messageCoreData, atbqVar.j(i, atnvVar.a(atbqVar)), Optional.of(cousVar));
                    return atik.a;
                }
                if (i == ((int) ((Number) this.h.b()).longValue()) - 1) {
                    coun counVar = this.i;
                    basd basdVarF = messageCoreData.F();
                    basdVarF.getClass();
                    eiju eijuVarB = counVar.b(basd.d(basdVarF), atbqVar, i);
                    eijuVarB.getClass();
                    atiyVar.c = 1;
                    if (fdxs.c(eijuVarB, atiyVar) == fcylVar) {
                        return fcylVar;
                    }
                } else {
                    this.f.a(messageCoreData, atbqVar.j(i, atnvVar.a(atbqVar)), Optional.of(cousVar));
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return atik.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(coyi coyiVar, MessageCoreData messageCoreData, athh athhVar, final int i, atjp atjpVar, ContentType contentType, boolean z, atii atiiVar, fcxy fcxyVar) throws Throwable {
        atiz atizVar;
        Object obj;
        atii atiiVar2;
        covb covbVar;
        if (fcxyVar instanceof atiz) {
            atizVar = (atiz) fcxyVar;
            int i2 = atizVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                atizVar.d = i2 - Integer.MIN_VALUE;
            } else {
                atizVar = new atiz(this, fcxyVar);
            }
        }
        Object obj2 = atizVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = atizVar.d;
        if (i3 == 0) {
            fctl.b(obj2);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.b, messageCoreData != null ? messageCoreData.C() : null);
            ekrdVar.X(cqnc.f, messageCoreData != null ? messageCoreData.F() : null);
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "handleSuccess", 374, "UploadStep.kt")).t("Upload succeeded. Was resumed: %s.", Boolean.valueOf(z));
            covb covbVar2 = coyiVar.a;
            aucl auclVar = covbVar2.a;
            aucj aucjVar = auclVar.c;
            if (aucjVar == null) {
                aucjVar = aucj.a;
            }
            atjpVar.h = aucjVar.d;
            aucj aucjVar2 = auclVar.c;
            if (aucjVar2 == null) {
                aucjVar2 = aucj.a;
            }
            String str = aucjVar2.f;
            str.getClass();
            atjpVar.f = ativ.a(str);
            if (messageCoreData != null) {
                coyz coyzVar = this.f;
                Optional optional = covbVar2.b;
                final fdap fdapVar = new fdap() { // from class: atit
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        emxb emxbVar = (emxb) emxe.a.createBuilder();
                        emxbVar.getClass();
                        emxbVar.copyOnWrite();
                        emxe emxeVar = (emxe) emxbVar.instance;
                        emxeVar.c = 1;
                        emxeVar.b = 1 | emxeVar.b;
                        evsn evsnVarBuild = emxbVar.build();
                        evsnVarBuild.getClass();
                        return ((atbq) obj3).j(i, (emxe) evsnVarBuild);
                    }
                };
                Optional map = optional.map(new Function() { // from class: atiu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        return fdapVar.invoke(obj3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                aucj aucjVar3 = auclVar.c;
                if (aucjVar3 == null) {
                    aucjVar3 = aucj.a;
                }
                coyzVar.d(messageCoreData, map, aucjVar3);
            }
            atjz atjzVar = this.e;
            obj = contentType;
            atizVar.a = obj;
            atiiVar2 = atiiVar;
            atizVar.e = atiiVar2;
            atizVar.f = covbVar2;
            atizVar.d = 1;
            if (atjzVar.n(athhVar, auclVar, atizVar) == fcylVar) {
                return fcylVar;
            }
            covbVar = covbVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            covb covbVar3 = atizVar.f;
            atii atiiVar3 = atizVar.e;
            obj = atizVar.a;
            fctl.b(obj2);
            covbVar = covbVar3;
            atiiVar2 = atiiVar3;
        }
        if (this.n.a()) {
            return new atii(null, (ContentType) obj, null, null, covbVar, null, null, null, null, null, atiiVar2.k, null, 3053);
        }
        return new atii(null, (ContentType) obj, null, null, covbVar, null, null, null, null, null, null, null, 4077);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object g(fcxy fcxyVar) {
        if (this.q != null) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrz ekrzVar = coie.j;
            atir atirVar = this.q;
            ekrdVar.X(ekrzVar, atirVar != null ? atirVar.b : null);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "pause", 479, "UploadStep.kt")).q("Pausing upload.");
            this.c.a(this.q);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        atja atjaVar;
        long jA;
        atii atiiVar2;
        atja atjaVar2;
        aubq aubqVar;
        Object objD;
        long j;
        atha athaVar2;
        Object obj;
        atii atiiVar3;
        atha athaVar3;
        aubq aubqVar2;
        if (fcxyVar instanceof atja) {
            atjaVar = (atja) fcxyVar;
            int i = atjaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                atjaVar.e = i - Integer.MIN_VALUE;
            } else {
                atjaVar = new atja(this, fcxyVar);
            }
        }
        atja atjaVar3 = atjaVar;
        Object obj2 = atjaVar3.c;
        Object obj3 = fcyl.a;
        int i2 = atjaVar3.e;
        if (i2 == 0) {
            fctl.b(obj2);
            aqzv aqzvVar = this.k;
            arac aracVar = this.p;
            boolean zA = aqzvVar.a();
            boolean zA2 = aracVar.a();
            if (!zA ? !(!atiiVar.a(zA2) || atiiVar.a == null || atiiVar.b == null) : !((!atiiVar.a(zA2) || atiiVar.a == null || atiiVar.b == null) && (atiiVar.j == null || atiiVar.d == null))) {
                throw new IllegalArgumentException("Invalid input in UploadStep.");
            }
            long jA2 = 0;
            if (this.l.a()) {
                Uri uri = atiiVar.a;
                if (uri != null) {
                    jA2 = this.m.a(uri);
                } else {
                    Uri uri2 = atiiVar.j;
                    if (uri2 != null) {
                        jA = this.m.a(uri2);
                    }
                    if (athaVar.a() != null) {
                        atjaVar3.e = 1;
                        Object objM = m(athaVar, atiiVar, jA, atjaVar3);
                        if (objM != obj3) {
                            return objM;
                        }
                    } else {
                        atiiVar2 = atiiVar;
                        atjaVar2 = atjaVar3;
                        aubqVar = athaVar.d;
                        if (aubqVar == null) {
                            throw new IllegalArgumentException("SelfIdentity is null in UploadStep.");
                        }
                        athh athhVar = athaVar.b;
                        atjaVar2.f = athaVar;
                        atjaVar2.g = atiiVar2;
                        atjaVar2.h = aubqVar;
                        atjaVar2.b = jA;
                        atjaVar2.e = 2;
                        objD = d(aubqVar, athhVar, atjaVar2);
                        if (objD != obj3) {
                            j = jA;
                            athaVar2 = athaVar;
                        }
                    }
                }
                jA = jA2;
                if (athaVar.a() != null) {
                }
            } else {
                jA = jA2;
                if (athaVar.a() != null) {
                }
            }
        }
        if (i2 == 1) {
            fctl.b(obj2);
            return obj2;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return obj2;
            }
            obj = atjaVar3.a;
            aubq aubqVar3 = atjaVar3.h;
            atiiVar3 = atjaVar3.g;
            athaVar3 = atjaVar3.f;
            fctl.b(obj2);
            atjaVar2 = atjaVar3;
            aubqVar2 = aubqVar3;
            cous cousVar = (cous) obj2;
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athaVar3.b);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 135, "UploadStep.kt")).t("Uploading encrypted file without messageCoreData. Has thumbnail: %s.", Boolean.valueOf(atiiVar3.f != null));
            atjaVar2.f = null;
            atjaVar2.g = null;
            atjaVar2.h = null;
            atjaVar2.a = null;
            atjaVar2.e = 4;
            Object objI = i(athaVar3, cousVar, aubqVar2, (evqs) obj, null, atiiVar3, null, atjaVar2);
            return objI != obj3 ? obj3 : objI;
        }
        long j2 = atjaVar3.b;
        aubq aubqVar4 = atjaVar3.h;
        atiiVar2 = atjaVar3.g;
        atha athaVar4 = atjaVar3.f;
        fctl.b(obj2);
        j = j2;
        aubqVar = aubqVar4;
        objD = obj2;
        athaVar2 = athaVar4;
        atjaVar2 = atjaVar3;
        obj = (evqs) objD;
        if (obj == null) {
            return atik.a;
        }
        athh athhVar2 = athaVar2.b;
        atjaVar2.f = athaVar2;
        atjaVar2.g = atiiVar2;
        atjaVar2.h = aubqVar;
        atjaVar2.a = obj;
        atjaVar2.e = 3;
        atiiVar3 = atiiVar2;
        Object objC = c(atiiVar3, athhVar2, j, atjaVar2);
        if (objC != obj3) {
            athaVar3 = athaVar2;
            obj2 = objC;
            aubqVar2 = aubqVar;
            cous cousVar2 = (cous) obj2;
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2;
            ekrdVar2.X(coie.j, athaVar3.b);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 135, "UploadStep.kt")).t("Uploading encrypted file without messageCoreData. Has thumbnail: %s.", Boolean.valueOf(atiiVar3.f != null));
            atjaVar2.f = null;
            atjaVar2.g = null;
            atjaVar2.h = null;
            atjaVar2.a = null;
            atjaVar2.e = 4;
            Object objI2 = i(athaVar3, cousVar2, aubqVar2, (evqs) obj, null, atiiVar3, null, atjaVar2);
            if (objI2 != obj3) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v21, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x016c, code lost:
    
        if (r3 != r11) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01b4, code lost:
    
        if (r3 != r11) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(atha athaVar, cous cousVar, aubq aubqVar, evqs evqsVar, MessageCoreData messageCoreData, atii atiiVar, atis atisVar, fcxy fcxyVar) throws Throwable {
        atjb atjbVar;
        Object obj;
        MessageCoreData messageCoreData2;
        atii atiiVar2;
        aubq aubqVar2;
        febb febbVar;
        atis atisVar2;
        evqs evqsVar2;
        febb febbVar2;
        Object objC;
        atha athaVar2;
        atii atiiVar3;
        atis atisVar3;
        MessageCoreData messageCoreData3;
        Object obj2;
        coyk coykVar;
        atha athaVar3 = athaVar;
        if (fcxyVar instanceof atjb) {
            atjbVar = (atjb) fcxyVar;
            int i = atjbVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                atjbVar.i = i - Integer.MIN_VALUE;
            } else {
                atjbVar = new atjb(this, fcxyVar);
            }
        }
        atjb atjbVar2 = atjbVar;
        Object objE = atjbVar2.g;
        Object obj3 = fcyl.a;
        int i2 = atjbVar2.i;
        try {
            if (i2 == 0) {
                fctl.b(objE);
                if (messageCoreData != null) {
                    this.f.c(messageCoreData);
                }
                athh athhVar = athaVar3.b;
                String strA = cova.a();
                strA.getClass();
                this.q = new atir(null, athhVar, strA, 1);
                febb febbVar3 = this.j;
                atjbVar2.j = athaVar3;
                obj = cousVar;
                atjbVar2.a = obj;
                atjbVar2.b = aubqVar;
                atjbVar2.c = evqsVar;
                atjbVar2.d = messageCoreData;
                atjbVar2.e = atiiVar;
                atjbVar2.k = atisVar;
                atjbVar2.f = febbVar3;
                atjbVar2.i = 1;
                if (febbVar3.g(atjbVar2) != obj3) {
                    messageCoreData2 = messageCoreData;
                    atiiVar2 = atiiVar;
                    aubqVar2 = aubqVar;
                    febbVar = febbVar3;
                    atisVar2 = atisVar;
                    evqsVar2 = evqsVar;
                }
                return obj3;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        fctl.b(objE);
                        return (atim) objE;
                    }
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objE);
                    return (atim) objE;
                }
                febbVar2 = (febb) atjbVar2.e;
                atisVar3 = (atis) atjbVar2.d;
                atii atiiVar4 = (atii) atjbVar2.c;
                messageCoreData3 = (MessageCoreData) atjbVar2.b;
                obj2 = atjbVar2.a;
                athaVar2 = atjbVar2.j;
                try {
                    fctl.b(objE);
                    atiiVar3 = atiiVar4;
                    coykVar = (coyk) objE;
                    febbVar2.h();
                    if (!(coykVar instanceof coyi)) {
                        coyi coyiVar = (coyi) coykVar;
                        athh athhVar2 = athaVar2.b;
                        int i3 = athaVar2.c;
                        atjp atjpVar = athaVar2.e;
                        ContentType contentType = (ContentType) ((cous) obj2).c().orElse(ContentType.d);
                        boolean z = atisVar3 != null;
                        atjbVar2.j = null;
                        atjbVar2.a = null;
                        atjbVar2.b = null;
                        atjbVar2.c = null;
                        atjbVar2.d = null;
                        atjbVar2.e = null;
                        atjbVar2.i = 3;
                        objE = f(coyiVar, messageCoreData3, athhVar2, i3, atjpVar, contentType, z, atiiVar3, atjbVar2);
                    } else {
                        if (coykVar instanceof coyh) {
                            return this.r.get() ? atij.a : atil.a;
                        }
                        if (!(coykVar instanceof coyj)) {
                            ekrw ekrwVarJ = a.j();
                            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                            ekrd ekrdVar = (ekrd) ekrwVarJ;
                            ekrdVar.X(cqnc.b, messageCoreData3 != null ? messageCoreData3.C() : null);
                            ekrdVar.X(cqnc.f, messageCoreData3 != null ? messageCoreData3.F() : null);
                            ekrdVar.X(coie.j, athaVar2.b);
                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "upload", 253, "UploadStep.kt")).r("Unknown upload response/failure. Attempt count: %s.", athaVar2.c);
                            return atik.a;
                        }
                        athh athhVar3 = athaVar2.b;
                        int i4 = athaVar2.c;
                        atjp atjpVar2 = athaVar2.e;
                        atjbVar2.j = null;
                        atjbVar2.a = null;
                        atjbVar2.b = null;
                        atjbVar2.c = null;
                        atjbVar2.d = null;
                        atjbVar2.e = null;
                        atjbVar2.i = 4;
                        objE = e((coyj) coykVar, messageCoreData3, athhVar3, i4, atjpVar2, (cous) obj2, atjbVar2);
                    }
                    return obj3;
                } catch (Throwable th) {
                    th = th;
                    febbVar2.h();
                    throw th;
                }
            }
            Object obj4 = atjbVar2.f;
            atis atisVar4 = atjbVar2.k;
            atii atiiVar5 = (atii) atjbVar2.e;
            messageCoreData2 = (MessageCoreData) atjbVar2.d;
            evqsVar2 = (evqs) atjbVar2.c;
            aubqVar2 = (aubq) atjbVar2.b;
            Object obj5 = atjbVar2.a;
            atha athaVar4 = atjbVar2.j;
            fctl.b(objE);
            atisVar2 = atisVar4;
            atiiVar2 = atiiVar5;
            obj = obj5;
            febbVar = obj4;
            athaVar3 = athaVar4;
            atir atirVar = this.q;
            atirVar.getClass();
            coir coirVar = this.d;
            atjbVar2.j = athaVar3;
            atjbVar2.a = obj;
            atjbVar2.b = messageCoreData2;
            atjbVar2.c = atiiVar2;
            atjbVar2.d = atisVar2;
            atjbVar2.e = febbVar;
            atjbVar2.k = null;
            atjbVar2.f = null;
            atjbVar2.i = 2;
            if (atisVar2 != null) {
                eiju eijuVarC = this.c.c((cous) obj, atirVar, coirVar, (String) atisVar2.b);
                eijuVarC.getClass();
                objC = fdxs.c(eijuVarC, atjbVar2);
            } else {
                eiju eijuVarB = this.c.b((cous) obj, atirVar, coirVar, evqsVar2, aubqVar2, athaVar3.c == 0);
                objC = eijuVarB != null ? fdxs.c(eijuVarB, atjbVar2) : null;
            }
            if (objC != obj3) {
                athaVar2 = athaVar3;
                atiiVar3 = atiiVar2;
                atisVar3 = atisVar2;
                febbVar2 = febbVar;
                objE = objC;
                messageCoreData3 = messageCoreData2;
                obj2 = obj;
                coykVar = (coyk) objE;
                febbVar2.h();
                if (!(coykVar instanceof coyi)) {
                }
            }
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            febbVar2 = febbVar;
            febbVar2.h();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean j() {
        return false;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v16, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0180 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(atha athaVar, atii atiiVar, long j, fcxy fcxyVar) throws Throwable {
        atjc atjcVar;
        MessageCoreData messageCoreData;
        atha athaVar2;
        aubq aubqVar;
        atii atiiVar2;
        long j2;
        Object obj;
        boolean z;
        boolean z2;
        cous cousVarJ;
        atii atiiVar3;
        aubq aubqVar2;
        atha athaVar3;
        atii atiiVar4;
        atha athaVar4;
        MessageCoreData messageCoreData2;
        Object obj2;
        if (fcxyVar instanceof atjc) {
            atjcVar = (atjc) fcxyVar;
            int i = atjcVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                atjcVar.f = i - Integer.MIN_VALUE;
            } else {
                atjcVar = new atjc(this, fcxyVar);
            }
        }
        atjc atjcVar2 = atjcVar;
        Object objC = atjcVar2.d;
        Object obj3 = fcyl.a;
        int i2 = atjcVar2.f;
        if (i2 == 0) {
            fctl.b(objC);
            MessageCoreData messageCoreDataA = athaVar.a();
            if (messageCoreDataA == null) {
                throw new IllegalArgumentException("MessageCoreData is null in UploadStep#uploadAfterSend.");
            }
            aubq aubqVarW = messageCoreDataA.w();
            aubqVarW.getClass();
            athh athhVar = athaVar.b;
            atjcVar2.g = athaVar;
            atjcVar2.h = atiiVar;
            atjcVar2.a = messageCoreDataA;
            atjcVar2.i = aubqVarW;
            atjcVar2.c = j;
            atjcVar2.f = 1;
            Object objD = d(aubqVarW, athhVar, atjcVar2);
            if (objD != obj3) {
                messageCoreData = messageCoreDataA;
                objC = objD;
                athaVar2 = athaVar;
                aubqVar = aubqVarW;
                atiiVar2 = atiiVar;
                j2 = j;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            Object obj4 = atjcVar2.b;
            aubqVar2 = atjcVar2.i;
            Object obj5 = atjcVar2.a;
            atiiVar4 = atjcVar2.h;
            athaVar4 = atjcVar2.g;
            fctl.b(objC);
            obj2 = obj4;
            messageCoreData2 = obj5;
            cousVarJ = (cous) objC;
            obj = obj2;
            messageCoreData = messageCoreData2;
            z2 = true;
            atiiVar3 = atiiVar4;
            athaVar3 = athaVar4;
            z = false;
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athaVar3.b);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "uploadAfterSend", 173, "UploadStep.kt")).H("Uploading file. Has thumbnail: %s. Is Encrypted: %s", atiiVar3.f != null ? z2 : z, messageCoreData.cB());
            aubqVar2.getClass();
            atjcVar2.g = null;
            atjcVar2.h = null;
            atjcVar2.a = null;
            atjcVar2.i = null;
            atjcVar2.b = null;
            atjcVar2.f = 3;
            Object objI = i(athaVar3, cousVarJ, aubqVar2, (evqs) obj, messageCoreData, atiiVar3, atiiVar3.l, atjcVar2);
            return objI == obj3 ? obj3 : objI;
        }
        j2 = atjcVar2.c;
        aubq aubqVar3 = atjcVar2.i;
        Object obj6 = atjcVar2.a;
        atii atiiVar5 = atjcVar2.h;
        athaVar2 = atjcVar2.g;
        fctl.b(objC);
        aubqVar = aubqVar3;
        atiiVar2 = atiiVar5;
        messageCoreData = obj6;
        obj = (evqs) objC;
        if (obj == null) {
            return atik.a;
        }
        if (messageCoreData.cB()) {
            athh athhVar2 = athaVar2.b;
            atjcVar2.g = athaVar2;
            atjcVar2.h = atiiVar2;
            atjcVar2.a = messageCoreData;
            atjcVar2.i = aubqVar;
            atjcVar2.b = obj;
            atjcVar2.f = 2;
            objC = c(atiiVar2, athhVar2, j2, atjcVar2);
            if (objC != obj3) {
                atiiVar4 = atiiVar2;
                aubqVar2 = aubqVar;
                athaVar4 = athaVar2;
                messageCoreData2 = messageCoreData;
                obj2 = obj;
                cousVarJ = (cous) objC;
                obj = obj2;
                messageCoreData = messageCoreData2;
                z2 = true;
                atiiVar3 = atiiVar4;
                athaVar3 = athaVar4;
                z = false;
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrdVar2.X(coie.j, athaVar3.b);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "uploadAfterSend", 173, "UploadStep.kt")).H("Uploading file. Has thumbnail: %s. Is Encrypted: %s", atiiVar3.f != null ? z2 : z, messageCoreData.cB());
                aubqVar2.getClass();
                atjcVar2.g = null;
                atjcVar2.h = null;
                atjcVar2.a = null;
                atjcVar2.i = null;
                atjcVar2.b = null;
                atjcVar2.f = 3;
                Object objI2 = i(athaVar3, cousVarJ, aubqVar2, (evqs) obj, messageCoreData, atiiVar3, atiiVar3.l, atjcVar2);
                if (objI2 == obj3) {
                }
            }
        }
        eksp ekspVar = cous.h;
        couc coucVar = new couc();
        Uri uri = atiiVar2.j;
        ContentType contentType = atiiVar2.d;
        if (contentType == null) {
            contentType = efne.i;
        }
        String string = contentType.toString();
        z = false;
        z2 = true;
        String str = String.format("%s.%s", Arrays.copyOf(new Object[]{UUID.randomUUID().toString(), ((AutoValue_ContentType) ContentType.e(string)).b}, 2));
        str.getClass();
        try {
            String strG = dfhq.g(uri, string);
            if (strG != null) {
                str = strG;
            }
        } catch (Exception unused) {
        }
        coucVar.f(str);
        coucVar.e(atiiVar2.j);
        coucVar.d(atiiVar2.d);
        coucVar.g(j2);
        evqs evqsVar = atiiVar2.h;
        if (evqsVar != null) {
            coucVar.i(evqsVar);
            coucVar.h(atiiVar2.i);
        }
        cousVarJ = coucVar.j();
        atiiVar3 = atiiVar2;
        aubqVar2 = aubqVar;
        athaVar3 = athaVar2;
        ekrw ekrwVarH22 = a.h();
        ekrwVarH22.X(eksq.a, "BugleFileTransfer");
        ekrd ekrdVar22 = (ekrd) ekrwVarH22;
        ekrdVar22.X(coie.j, athaVar3.b);
        ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/UploadStep", "uploadAfterSend", 173, "UploadStep.kt")).H("Uploading file. Has thumbnail: %s. Is Encrypted: %s", atiiVar3.f != null ? z2 : z, messageCoreData.cB());
        aubqVar2.getClass();
        atjcVar2.g = null;
        atjcVar2.h = null;
        atjcVar2.a = null;
        atjcVar2.i = null;
        atjcVar2.b = null;
        atjcVar2.f = 3;
        Object objI22 = i(athaVar3, cousVarJ, aubqVar2, (evqs) obj, messageCoreData, atiiVar3, atiiVar3.l, atjcVar2);
        if (objI22 == obj3) {
        }
    }
}
