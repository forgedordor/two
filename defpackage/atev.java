package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.communication.synapse.security.scytale.MediaEncryptor;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atev implements athk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep");
    private final Context b;
    private final eygg c;
    private final cqmz d;
    private final atjz e;
    private final cbtl f;
    private final aqvb g;
    private final atjr h;
    private final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atev(Context context, eygg eyggVar, cqmz cqmzVar, atjz atjzVar, cbtl cbtlVar, aqvb aqvbVar, int i) {
        this.b = context;
        this.c = eyggVar;
        this.d = cqmzVar;
        this.e = atjzVar;
        this.f = cbtlVar;
        this.g = aqvbVar;
        this.i = i;
        this.h = i == 1 ? atjr.f : atjr.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final eyfn m(MediaEncryptor mediaEncryptor, ContentType contentType) {
        eyfl eyflVarA = eyfk.a((eyfm) eyfn.a.createBuilder());
        eyflVarA.d(evqs.x(mediaEncryptor.getKeyMaterial()));
        eyflVarA.b(evqs.x(mediaEncryptor.getDigest()));
        eyflVarA.e(mediaEncryptor.getVersion());
        Object objFM = new atal().fH().fM(contentType);
        objFM.getClass();
        eyflVarA.c((aubx) objFM);
        return eyflVarA.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object b(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cbtk cbtkVar, atii atiiVar, atha athaVar, fcxy fcxyVar) throws Throwable {
        ateq ateqVar;
        cbtj cbtjVarB;
        atii atiiVar2 = atiiVar;
        if (fcxyVar instanceof ateq) {
            ateqVar = (ateq) fcxyVar;
            int i = ateqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ateqVar.c = i - Integer.MIN_VALUE;
            } else {
                ateqVar = new ateq(this, fcxyVar);
            }
        }
        Object obj = ateqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ateqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            athh athhVar = athaVar.b;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep", "encryptFile", 95, "EncryptionStep.kt")).q("Encrypting file.");
            try {
                Uri uri = atiiVar2.a;
                if (uri == null) {
                    throw new IllegalArgumentException("File URI must be present.");
                }
                ContentType contentType = atiiVar2.b;
                String strG = dfhq.g(uri, String.valueOf(contentType));
                strG.getClass();
                contentType.getClass();
                cbtjVarB = cbtkVar.b(uri, strG, contentType.toString());
                cbtf cbtfVar = cbtjVarB.b;
                if (cbtfVar instanceof cbte) {
                    athaVar.e.i = new Integer(((cbte) cbtfVar).a.e);
                }
                atjz atjzVar = this.e;
                ateqVar.d = atiiVar2;
                ateqVar.e = cbtjVarB;
                ateqVar.c = 1;
                if (atjzVar.l(athhVar, cbtfVar, ateqVar) == fcylVar) {
                    return fcylVar;
                }
            } catch (FileNotFoundException e) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarI).g(e);
                ekrdVar2.X(coie.j, athaVar.b);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep", "encryptFile", 109, "EncryptionStep.kt")).t("Failed to get input stream for file: %s", atiiVar2.a);
                return atik.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbtj cbtjVar = ateqVar.e;
            atii atiiVar3 = ateqVar.d;
            fctl.b(obj);
            cbtjVarB = cbtjVar;
            atiiVar2 = atiiVar3;
        }
        cbqz cbqzVar = atiiVar2.k;
        ContentType contentTypeA = atep.a(cbqzVar);
        String strB = atep.b(cbqzVar);
        evqs evqsVar = atiiVar2.h;
        ContentType contentType2 = atiiVar2.i;
        evqs evqsVar2 = atiiVar2.f;
        ContentType contentType3 = atiiVar2.g;
        Uri uri2 = atiiVar2.a;
        return new atii(cbtjVarB.a, contentTypeA, strB, atiiVar2.b, null, evqsVar2, contentType3, evqsVar, contentType2, uri2, cbqzVar, null, 2064);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(athh athhVar, MediaEncryptor mediaEncryptor, Uri uri, ContentType contentType, fcxy fcxyVar) throws Throwable {
        ater aterVar;
        Object obj;
        fdci fdciVar;
        Object obj2;
        Uri uri2 = uri;
        if (fcxyVar instanceof ater) {
            aterVar = (ater) fcxyVar;
            int i = aterVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aterVar.e = i - Integer.MIN_VALUE;
            } else {
                aterVar = new ater(this, fcxyVar);
            }
        }
        Object obj3 = aterVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = aterVar.e;
        if (i2 == 0) {
            fctl.b(obj3);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep", "encryptFileOld", 245, "EncryptionStep.kt")).q("Encrypting file.");
            try {
                InputStream inputStreamF = this.d.f(uri2);
                fdci fdciVar2 = new fdci();
                epqr epqrVar = new epqr(inputStreamF, mediaEncryptor, 1);
                try {
                    Uri uriG = bxlf.g(epqrVar, this.b);
                    uriG.getClass();
                    fdciVar2.a = uriG;
                    fczl.a(epqrVar, null);
                    eyfm eyfmVar = (eyfm) m(mediaEncryptor, contentType).toBuilder();
                    String strG = dfhq.g(uri2, contentType.toString());
                    strG.getClass();
                    eyfmVar.copyOnWrite();
                    eyfn eyfnVar = (eyfn) eyfmVar.instance;
                    eyfnVar.b |= 8;
                    eyfnVar.f = strG;
                    evsn evsnVarBuild = eyfmVar.build();
                    evsnVarBuild.getClass();
                    aterVar.a = uri2;
                    aterVar.b = contentType;
                    aterVar.f = fdciVar2;
                    aterVar.e = 1;
                    if (this.e.m(athhVar, (eyfn) evsnVarBuild, aterVar) == fcylVar) {
                        return fcylVar;
                    }
                    obj = contentType;
                    fdciVar = fdciVar2;
                    obj2 = uri2;
                } finally {
                }
            } catch (FileNotFoundException e) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarI).g(e);
                ekrdVar2.X(coie.j, athhVar);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep", "encryptFileOld", 254, "EncryptionStep.kt")).t("Failed to get input stream for file: %s", uri2);
                return atik.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = aterVar.f;
            obj = aterVar.b;
            Object obj4 = aterVar.a;
            fctl.b(obj3);
            obj2 = obj4;
        }
        Uri uri3 = (Uri) fdciVar.a;
        cbqz cbqzVar = cbqz.b;
        return new atii(uri3, atep.a(cbqzVar), atep.b(cbqzVar), (ContentType) obj, null, null, null, null, null, (Uri) obj2, null, null, 3568);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cbtk cbtkVar, atii atiiVar, atha athaVar, fcxy fcxyVar) throws Throwable {
        ates atesVar;
        cbti cbtiVarA;
        atii atiiVar2 = atiiVar;
        if (fcxyVar instanceof ates) {
            atesVar = (ates) fcxyVar;
            int i = atesVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atesVar.c = i - Integer.MIN_VALUE;
            } else {
                atesVar = new ates(this, fcxyVar);
            }
        }
        Object obj = atesVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atesVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            athh athhVar = athaVar.b;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep", "encryptThumbnail", 147, "EncryptionStep.kt")).q("Encrypting thumbnail.");
            evqs evqsVar = atiiVar2.f;
            if (evqsVar == null) {
                throw new IllegalArgumentException("Thumbnail bytes must be present.");
            }
            byte[] bArrI = evqsVar.I();
            bArrI.getClass();
            ContentType contentType = atiiVar2.b;
            contentType.getClass();
            cbtiVarA = cbtkVar.a(bArrI, contentType.toString());
            cbtf cbtfVar = cbtiVarA.b;
            if (cbtfVar instanceof cbte) {
                athaVar.e.i = new Integer(((cbte) cbtfVar).a.e);
            }
            atjz atjzVar = this.e;
            atesVar.d = atiiVar2;
            atesVar.e = cbtiVarA;
            atesVar.c = 1;
            if (atjzVar.p(athhVar, cbtfVar, atesVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbti cbtiVar = atesVar.e;
            atii atiiVar3 = atesVar.d;
            fctl.b(obj);
            cbtiVarA = cbtiVar;
            atiiVar2 = atiiVar3;
        }
        cbqz cbqzVar = atiiVar2.k;
        ContentType contentTypeA = atep.a(cbqzVar);
        String strB = atep.b(cbqzVar);
        evqs evqsVar2 = atiiVar2.f;
        return new atii(null, contentTypeA, strB, atiiVar2.b, null, cbtiVarA.a, null, evqsVar2, null, null, null, null, 3921);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(athh athhVar, MediaEncryptor mediaEncryptor, evqs evqsVar, ContentType contentType, fcxy fcxyVar) throws Throwable {
        atet atetVar;
        Object obj;
        byte[] bArr;
        Object obj2;
        if (fcxyVar instanceof atet) {
            atetVar = (atet) fcxyVar;
            int i = atetVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                atetVar.e = i - Integer.MIN_VALUE;
            } else {
                atetVar = new atet(this, fcxyVar);
            }
        }
        Object obj3 = atetVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = atetVar.e;
        if (i2 == 0) {
            fctl.b(obj3);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep", "encryptThumbnailOld", 221, "EncryptionStep.kt")).q("Encrypting thumbnail.");
            byte[] bArr2 = (byte[]) bwlb.a(mediaEncryptor.encrypt(evqsVar.I(), true));
            atjz atjzVar = this.e;
            eyfn eyfnVarM = m(mediaEncryptor, contentType);
            atetVar.a = evqsVar;
            atetVar.b = contentType;
            atetVar.f = bArr2;
            atetVar.e = 1;
            if (atjzVar.q(athhVar, eyfnVarM, atetVar) == fcylVar) {
                return fcylVar;
            }
            obj = contentType;
            bArr = bArr2;
            obj2 = evqsVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = atetVar.f;
            obj = atetVar.b;
            obj2 = atetVar.a;
            fctl.b(obj3);
        }
        cbqz cbqzVar = cbqz.b;
        return new atii(null, atep.a(cbqzVar), atep.b(cbqzVar), (ContentType) obj, null, evqs.x(bArr), null, evqs.x(((evqs) obj2).I()), null, null, null, null, 3921);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object g(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) {
        cbqz cbqzVarQ;
        int i = this.i;
        if ((i != 2 || atiiVar.a == null || atiiVar.b == null) && (i != 1 || atiiVar.f == null || atiiVar.b == null)) {
            throw new IllegalArgumentException("Invalid input in EncryptionStep.");
        }
        if (atiiVar.b == null) {
            throw new IllegalArgumentException("Content type must be present.");
        }
        if (!this.g.a()) {
            return i(athaVar, atiiVar, fcxyVar);
        }
        MessageCoreData messageCoreDataA = athaVar.a();
        if (messageCoreDataA == null || (cbqzVarQ = messageCoreDataA.Q()) == null) {
            cbqzVarQ = atiiVar.k;
        }
        if (!cbqzVarQ.e()) {
            if (!cbqzVarQ.f()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(coie.j, athaVar.b);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/EncryptionStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 77, "EncryptionStep.kt")).q("not configured to support encryption, falling back to Scytale");
            }
            cbqzVarQ = cbqz.b;
        }
        cbtk cbtkVarA = this.f.a(cbqzVarQ);
        return i == 1 ? e(cbtkVarA, atiiVar, athaVar, fcxyVar) : c(cbtkVarA, atiiVar, athaVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
    
        if (r10 != r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        ateu ateuVar;
        if (fcxyVar instanceof ateu) {
            ateuVar = (ateu) fcxyVar;
            int i = ateuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ateuVar.c = i - Integer.MIN_VALUE;
            } else {
                ateuVar = new ateu(this, fcxyVar);
            }
        }
        ateu ateuVar2 = ateuVar;
        Object objD = ateuVar2.a;
        Object obj = fcyl.a;
        int i2 = ateuVar2.c;
        if (i2 == 0) {
            fctl.b(objD);
            this.c.b();
            MediaEncryptor mediaEncryptor = (MediaEncryptor) bwlb.a(MediaEncryptor.createEncryptorInstance());
            athaVar.e.i = new Integer(mediaEncryptor.getVersion());
            if (this.i == 1) {
                evqs evqsVar = atiiVar.f;
                if (evqsVar == null) {
                    throw new IllegalArgumentException("Thumbnail bytes must be present.");
                }
                athh athhVar = athaVar.b;
                mediaEncryptor.getClass();
                ContentType contentType = atiiVar.b;
                contentType.getClass();
                ateuVar2.c = 1;
                Object objF = f(athhVar, mediaEncryptor, evqsVar, contentType, ateuVar2);
                if (objF != obj) {
                    return objF;
                }
            } else {
                athh athhVar2 = athaVar.b;
                mediaEncryptor.getClass();
                Uri uri = atiiVar.a;
                uri.getClass();
                ContentType contentType2 = atiiVar.b;
                contentType2.getClass();
                ateuVar2.d = atiiVar;
                ateuVar2.c = 2;
                objD = d(athhVar2, mediaEncryptor, uri, contentType2, ateuVar2);
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objD);
            return objD;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        atiiVar = ateuVar2.d;
        fctl.b(objD);
        atim atimVar = (atim) objD;
        if (!(atimVar instanceof atii)) {
            return atimVar;
        }
        return atii.b((atii) atimVar, atiiVar.f, atiiVar.g, atiiVar.h, atiiVar.i, atiiVar.k, 2591);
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
}
