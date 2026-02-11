package com.google.android.libraries.subscriptions.restore;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.provider.Telephony;
import android.telephony.PhoneNumberUtils;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.libraries.subscriptions.restore.IG1Restore;
import defpackage.a;
import defpackage.ecos;
import defpackage.ecot;
import defpackage.ecou;
import defpackage.ecov;
import defpackage.ecox;
import defpackage.ecoy;
import defpackage.ecoz;
import defpackage.ecpa;
import defpackage.ecpb;
import defpackage.ecpe;
import defpackage.ecph;
import defpackage.ecpi;
import defpackage.ecpj;
import defpackage.ecpk;
import defpackage.ecpl;
import defpackage.ejwh;
import defpackage.ekfw;
import defpackage.ekgb;
import defpackage.ekgi;
import defpackage.ekgp;
import defpackage.ekoj;
import defpackage.elec;
import defpackage.elei;
import defpackage.elek;
import j$.time.Instant;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.Set;
import java.util.zip.InflaterInputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class G1Restore extends IG1Restore.Stub {
    private final Context a;
    private final ecpb b;
    private final ecpa c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: $r8$lambda$oufppheGWGrvC-nxm-Ywl0kdQKQ, reason: not valid java name */
    public static /* synthetic */ boolean m347$r8$lambda$oufppheGWGrvCnxmYwl0kdQKQ(G1Restore g1Restore) {
        Context context = g1Restore.a;
        return ejwh.a(Telephony.Sms.getDefaultSmsPackage(context), context.getPackageName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public G1Restore(Context context, ecpb ecpbVar, ecpa ecpaVar) {
        this.a = context;
        this.b = ecpbVar;
        this.c = ecpaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ecpa defaultConfig() {
        return new ecoz();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:418:0x0897 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:441:0x08ed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:531:0x01b2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:540:0x0181 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX DEBUG: Type inference failed for r0v76. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r12v32. Raw type applied. Possible types: E */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x060e A[Catch: all -> 0x0612, TRY_LEAVE, TryCatch #23 {all -> 0x0612, blocks: (B:298:0x05e1, B:313:0x060e, B:310:0x0609, B:309:0x0606, B:265:0x0558, B:268:0x0560, B:291:0x05c7, B:296:0x05d9, B:300:0x05f3, B:294:0x05ce, B:288:0x05c2, B:287:0x05bf, B:271:0x0592, B:274:0x059a, B:277:0x05a3, B:278:0x05a9, B:279:0x05b1, B:284:0x05ba, B:306:0x0601), top: B:520:0x05e1, inners: #18, #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x06a8 A[Catch: all -> 0x06b1, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x06b1, blocks: (B:325:0x068a, B:333:0x06a8, B:340:0x06b8, B:342:0x06fa, B:348:0x0719), top: B:494:0x068a }] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x06b8 A[Catch: all -> 0x06b1, TRY_ENTER, TryCatch #9 {all -> 0x06b1, blocks: (B:325:0x068a, B:333:0x06a8, B:340:0x06b8, B:342:0x06fa, B:348:0x0719), top: B:494:0x068a }] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x070b A[Catch: all -> 0x0852, TRY_LEAVE, TryCatch #22 {all -> 0x0852, blocks: (B:331:0x069f, B:338:0x06b4, B:344:0x0702, B:346:0x070b, B:350:0x0724), top: B:518:0x069f }] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x07e0 A[Catch: all -> 0x0897, TryCatch #26 {all -> 0x0897, blocks: (B:386:0x07c6, B:352:0x0735, B:354:0x0759, B:385:0x07be, B:387:0x07cc, B:389:0x07e0, B:390:0x07e9, B:392:0x0801, B:393:0x080a, B:395:0x081a, B:397:0x0834, B:398:0x083d, B:399:0x0840, B:405:0x085b, B:407:0x0866, B:408:0x086b, B:410:0x086f, B:411:0x0874, B:413:0x0878, B:414:0x087d, B:415:0x088c, B:416:0x088d, B:417:0x0896, B:356:0x0762, B:363:0x0794, B:380:0x07b3, B:379:0x07b0, B:382:0x07b5, B:383:0x07bc, B:358:0x0780, B:361:0x078f, B:372:0x07a6, B:371:0x07a3, B:368:0x079e, B:359:0x078a, B:376:0x07ab, B:357:0x077a), top: B:526:0x0735, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0801 A[Catch: all -> 0x0897, TryCatch #26 {all -> 0x0897, blocks: (B:386:0x07c6, B:352:0x0735, B:354:0x0759, B:385:0x07be, B:387:0x07cc, B:389:0x07e0, B:390:0x07e9, B:392:0x0801, B:393:0x080a, B:395:0x081a, B:397:0x0834, B:398:0x083d, B:399:0x0840, B:405:0x085b, B:407:0x0866, B:408:0x086b, B:410:0x086f, B:411:0x0874, B:413:0x0878, B:414:0x087d, B:415:0x088c, B:416:0x088d, B:417:0x0896, B:356:0x0762, B:363:0x0794, B:380:0x07b3, B:379:0x07b0, B:382:0x07b5, B:383:0x07bc, B:358:0x0780, B:361:0x078f, B:372:0x07a6, B:371:0x07a3, B:368:0x079e, B:359:0x078a, B:376:0x07ab, B:357:0x077a), top: B:526:0x0735, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x081a A[Catch: all -> 0x0897, TryCatch #26 {all -> 0x0897, blocks: (B:386:0x07c6, B:352:0x0735, B:354:0x0759, B:385:0x07be, B:387:0x07cc, B:389:0x07e0, B:390:0x07e9, B:392:0x0801, B:393:0x080a, B:395:0x081a, B:397:0x0834, B:398:0x083d, B:399:0x0840, B:405:0x085b, B:407:0x0866, B:408:0x086b, B:410:0x086f, B:411:0x0874, B:413:0x0878, B:414:0x087d, B:415:0x088c, B:416:0x088d, B:417:0x0896, B:356:0x0762, B:363:0x0794, B:380:0x07b3, B:379:0x07b0, B:382:0x07b5, B:383:0x07bc, B:358:0x0780, B:361:0x078f, B:372:0x07a6, B:371:0x07a3, B:368:0x079e, B:359:0x078a, B:376:0x07ab, B:357:0x077a), top: B:526:0x0735, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0906 A[Catch: IOException -> 0x0944, TRY_LEAVE, TryCatch #12 {IOException -> 0x0944, blocks: (B:24:0x00ab, B:75:0x0188, B:76:0x018d, B:78:0x0193, B:446:0x0902, B:448:0x0906, B:445:0x08fa), top: B:499:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0928 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0185 A[EDGE_INSN: B:537:0x0185->B:74:0x0185 BREAK  A[LOOP:0: B:27:0x00c9->B:73:0x0181], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0172 A[Catch: all -> 0x0163, TRY_ENTER, TryCatch #2 {all -> 0x0163, blocks: (B:30:0x00d3, B:32:0x00dc, B:35:0x00ec, B:37:0x00f2, B:39:0x00fa, B:40:0x00ff, B:43:0x0109, B:48:0x0116, B:62:0x0158, B:53:0x0122, B:55:0x0132, B:60:0x0140, B:61:0x0145, B:63:0x015c, B:33:0x00e4, B:70:0x0172, B:72:0x017e), top: B:481:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0193 A[Catch: IOException -> 0x0944, TRY_LEAVE, TryCatch #12 {IOException -> 0x0944, blocks: (B:24:0x00ab, B:75:0x0188, B:76:0x018d, B:78:0x0193, B:446:0x0902, B:448:0x0906, B:445:0x08fa), top: B:499:0x00ab }] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.libraries.subscriptions.restore.IG1Restore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int requestRestore(Uri uri, Uri uri2, Uri uri3) throws Throwable {
        long orCreateThreadId;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        long j;
        ekgp ekgpVarC;
        ecph ecphVar;
        int i;
        BufferedReader bufferedReader;
        Throwable th;
        elek elekVar;
        Queue queue;
        int i2;
        int i3;
        int i4;
        ecph ecphVar2;
        ecph ecphVar3;
        String str;
        Iterator it;
        int i5;
        Iterator it2;
        int i6;
        int i7;
        int i8;
        int i9;
        ecph ecphVar4;
        ecph ecphVar5;
        ecov ecovVar;
        ecph ecphVar6;
        JsonReader jsonReader;
        Throwable th2;
        int i10;
        ecos ecosVar;
        long j2;
        int i11;
        String strNextString;
        int iNextInt;
        ekgb ekgbVar;
        ekgb ekgbVar2;
        ContentResolver contentResolver;
        ecph ecphVar7;
        Uri uriBuild;
        ContentValues contentValues;
        String str2;
        String str3;
        int i12;
        ecpe ecpeVar;
        int size;
        int i13;
        ContentResolver contentResolver2;
        Uri uriInsert;
        ContentValues contentValues2;
        int size2;
        int i14;
        int i15;
        StringBuilder sb;
        int i16;
        int i17;
        int i18;
        if (this.c.a()) {
            this.b.a(Binder.getCallingUid());
        }
        Context context = this.a;
        ContentResolver contentResolver3 = context.getContentResolver();
        ecov ecovVar2 = new ecov(contentResolver3, uri, uri2, uri3);
        try {
            orCreateThreadId = Telephony.Threads.getOrCreateThreadId(context, (Set<String>) Collections.singleton("ʼUNKNOWN_SENDER!ʼ"));
        } catch (RuntimeException unused) {
            orCreateThreadId = 0;
        }
        ecox ecoxVar = new ecox(new ecpj(context, orCreateThreadId));
        SubscriptionManager subscriptionManager = (SubscriptionManager) this.a.getSystemService(SubscriptionManager.class);
        if (subscriptionManager == null || (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) == null) {
            ekgpVarC = ekoj.a;
            j = 0;
            ecphVar = new ecph(ecovVar2, new ecpk(contentResolver3, ecoxVar, ecovVar2, ekgpVarC), new ecoy(this));
            ecov ecovVar3 = ecphVar.d;
            bufferedReader = new BufferedReader(new InputStreamReader(ecovVar3.a.openInputStream(ecovVar3.b)));
            ArrayList arrayList = new ArrayList();
            elekVar = new elek(bufferedReader);
            while (true) {
                queue = elekVar.e;
                i2 = -1;
                i3 = 0;
                if (queue.peek() != null) {
                }
            }
            bufferedReader.close();
            it = arrayList.iterator();
            i5 = 0;
            ecph ecphVar8 = ecphVar2;
            while (it.hasNext()) {
            }
            int i19 = i3;
            if (i5 != 0) {
            }
        } else {
            ekgi ekgiVar = new ekgi();
            for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                String numberToE164 = PhoneNumberUtils.formatNumberToE164(subscriptionInfo.getNumber(), subscriptionInfo.getCountryIso().toUpperCase(Locale.US));
                if (numberToE164 != null) {
                    ekgiVar.i(numberToE164, Integer.valueOf(subscriptionInfo.getSubscriptionId()));
                }
            }
            j = 0;
            ekgpVarC = ekgiVar.c();
            ecphVar = new ecph(ecovVar2, new ecpk(contentResolver3, ecoxVar, ecovVar2, ekgpVarC), new ecoy(this));
            try {
                ecov ecovVar32 = ecphVar.d;
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(ecovVar32.a.openInputStream(ecovVar32.b)));
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        elekVar = new elek(bufferedReader);
                        while (true) {
                            queue = elekVar.e;
                            i2 = -1;
                            i3 = 0;
                            if (queue.peek() != null) {
                                try {
                                    CharBuffer charBuffer = elekVar.c;
                                    charBuffer.clear();
                                    Reader reader = elekVar.b;
                                    if (reader != null) {
                                        char[] cArr = elekVar.d;
                                        i4 = reader.read(cArr, 0, cArr.length);
                                    } else {
                                        i4 = elekVar.a.read(charBuffer);
                                    }
                                    if (i4 == -1) {
                                        elei eleiVar = elekVar.f;
                                        if (eleiVar.b || eleiVar.a.length() > 0) {
                                            eleiVar.b();
                                        }
                                        str = (String) queue.poll();
                                        if (str != null) {
                                            break;
                                        }
                                        String strTrim = str.trim();
                                        if (strTrim.endsWith("_mms_backup")) {
                                            arrayList2.add(strTrim);
                                        }
                                    } else {
                                        elei eleiVar2 = elekVar.f;
                                        char[] cArr2 = elekVar.d;
                                        if (eleiVar2.b && i4 > 0) {
                                            char c = cArr2[0];
                                            eleiVar2.b();
                                            if (c == '\n') {
                                                i3 = 1;
                                            }
                                        }
                                        int i20 = i3;
                                        ecphVar2 = ecphVar2;
                                        while (i3 < i4) {
                                            char c2 = cArr2[i3];
                                            if (c2 != '\n') {
                                                ecphVar3 = ecphVar2;
                                                if (c2 == '\r') {
                                                    int i21 = i3 + 1;
                                                    ?? r17 = i3;
                                                    eleiVar2.a.append(cArr2, i20, i3 - i20);
                                                    eleiVar2.b = true;
                                                    if (i21 < i4) {
                                                        char c3 = cArr2[i21];
                                                        eleiVar2.b();
                                                        if (c3 == '\n') {
                                                        }
                                                        i20 = i21 + 1;
                                                        i3 = i21;
                                                        ecphVar3 = r17;
                                                    }
                                                    i21 = r17 == true ? 1 : 0;
                                                    i20 = i21 + 1;
                                                    i3 = i21;
                                                    ecphVar3 = r17;
                                                }
                                            } else {
                                                ?? r172 = i3;
                                                int i22 = (r172 == true ? 1 : 0) + 1;
                                                eleiVar2.a.append(cArr2, i20, (r172 == true ? 1 : 0) - i20);
                                                eleiVar2.b();
                                                i20 = i22;
                                                i3 = r172 == true ? 1 : 0;
                                                ecphVar3 = r172;
                                            }
                                            i3++;
                                            ecphVar2 = ecphVar3;
                                        }
                                        eleiVar2.a.append(cArr2, i20, i4 - i20);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i = 1;
                                    try {
                                        try {
                                            bufferedReader.close();
                                            throw th;
                                        } catch (Throwable th4) {
                                            th.addSuppressed(th4);
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        try {
                                            throw new IOException("Unable to read of list backup filenames", th);
                                        } catch (IOException e) {
                                            e = e;
                                            Log.e(ecph.a, "Could not enumerate backup files", e);
                                            return i;
                                        }
                                    }
                                }
                            } else {
                                str = (String) queue.poll();
                                if (str != null) {
                                }
                            }
                        }
                        bufferedReader.close();
                        it = arrayList2.iterator();
                        i5 = 0;
                        ecph ecphVar82 = ecphVar2;
                        while (it.hasNext()) {
                            String str4 = (String) it.next();
                            ecpi ecpiVar = ecphVar.b;
                            try {
                                ecovVar = ((ecpk) ecpiVar).j;
                            } catch (IOException e2) {
                                e = e2;
                                it2 = it;
                                ecphVar82 = ecphVar;
                                i6 = i3;
                                i7 = i5;
                                i8 = i2;
                            }
                            try {
                                JsonReader jsonReader2 = new JsonReader(new InputStreamReader(new InflaterInputStream(ecovVar.a.openInputStream(ecovVar.c.buildUpon().appendEncodedPath(ecov.a(str4)).build())), StandardCharsets.UTF_8));
                                try {
                                    jsonReader2.beginArray();
                                    i10 = i3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    it2 = it;
                                    ecphVar6 = ecphVar;
                                    i6 = i3;
                                    i7 = i5;
                                    jsonReader = jsonReader2;
                                    i8 = i2;
                                }
                                while (jsonReader2.hasNext()) {
                                    ContentValues contentValues3 = ecpk.d;
                                    int size3 = contentValues3.size() + 5;
                                    i8 = i2;
                                    try {
                                        ecosVar = new ecos();
                                        i6 = i3;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        it2 = it;
                                        ecphVar6 = ecphVar;
                                        i6 = i3;
                                    }
                                    try {
                                        ecosVar.a = new ContentValues(size3);
                                        ecosVar.b(Collections.EMPTY_LIST);
                                        ecosVar.c(Collections.EMPTY_LIST);
                                        ecosVar.a().putAll(contentValues3);
                                        jsonReader2.beginObject();
                                        j2 = -1;
                                        i11 = i6;
                                        strNextString = null;
                                        iNextInt = 106;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        it2 = it;
                                        ecphVar6 = ecphVar;
                                        i7 = i5;
                                        jsonReader = jsonReader2;
                                        th2 = th;
                                        ecphVar82 = ecphVar6;
                                        try {
                                            jsonReader.close();
                                            throw th2;
                                        } catch (Throwable th9) {
                                            th2.addSuppressed(th9);
                                            throw th2;
                                        }
                                    }
                                    while (true) {
                                        it2 = it;
                                        i7 = i5;
                                        ecpi ecpiVar2 = ecpiVar;
                                        jsonReader = jsonReader2;
                                        if (jsonReader2.hasNext()) {
                                            int i23 = i10;
                                            try {
                                                String strNextName = jsonReader.nextName();
                                                switch (strNextName.hashCode()) {
                                                    case -1970432114:
                                                        if (strNextName.equals("mms_body")) {
                                                            i16 = 4;
                                                            break;
                                                        } else {
                                                            i16 = i8;
                                                            break;
                                                        }
                                                    case -1836388042:
                                                        if (strNextName.equals("mms_addresses")) {
                                                            i16 = 1;
                                                            break;
                                                        }
                                                        break;
                                                    case -1716307998:
                                                        if (strNextName.equals("archived")) {
                                                            i16 = 7;
                                                            break;
                                                        }
                                                        break;
                                                    case -1140839456:
                                                        if (strNextName.equals("mms_charset")) {
                                                            i16 = 5;
                                                            break;
                                                        }
                                                        break;
                                                    case -1083079732:
                                                        if (strNextName.equals("m_type")) {
                                                            i16 = 12;
                                                            break;
                                                        }
                                                        break;
                                                    case -891548977:
                                                        if (strNextName.equals("sub_cs")) {
                                                            i16 = 9;
                                                            break;
                                                        }
                                                        break;
                                                    case -886061381:
                                                        if (strNextName.equals("self_phone")) {
                                                            i16 = i6;
                                                            break;
                                                        }
                                                        break;
                                                    case -738997328:
                                                        if (strNextName.equals("attachments")) {
                                                            i16 = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case -347287174:
                                                        if (strNextName.equals("recipients")) {
                                                            i16 = 6;
                                                            break;
                                                        }
                                                        break;
                                                    case -248892023:
                                                        if (strNextName.equals("date_sent")) {
                                                            i16 = 11;
                                                            break;
                                                        }
                                                        break;
                                                    case 118:
                                                        if (strNextName.equals("v")) {
                                                            i16 = 13;
                                                            break;
                                                        }
                                                        break;
                                                    case 114240:
                                                        if (strNextName.equals("sub")) {
                                                            i16 = 8;
                                                            break;
                                                        }
                                                        break;
                                                    case 3063838:
                                                        if (strNextName.equals("ct_l")) {
                                                            i16 = 15;
                                                            break;
                                                        }
                                                        break;
                                                    case 3076014:
                                                        if (strNextName.equals("date")) {
                                                            i16 = 10;
                                                            break;
                                                        }
                                                        break;
                                                    case 3496342:
                                                        if (strNextName.equals("read")) {
                                                            i16 = 17;
                                                            break;
                                                        }
                                                        break;
                                                    case 3534077:
                                                        if (strNextName.equals("smil")) {
                                                            i16 = 3;
                                                            break;
                                                        }
                                                        break;
                                                    case 110619260:
                                                        if (strNextName.equals("tr_id")) {
                                                            i16 = 16;
                                                            break;
                                                        }
                                                        break;
                                                    case 1344056333:
                                                        if (strNextName.equals("msg_box")) {
                                                            i16 = 14;
                                                            break;
                                                        }
                                                        break;
                                                }
                                                switch (i16) {
                                                    case 0:
                                                        String strNextString2 = jsonReader.nextString();
                                                        ekgp ekgpVar = ((ecpk) ecpiVar2).i;
                                                        if (ekgpVar.containsKey(strNextString2)) {
                                                            ecosVar.a().put("sub_id", (Integer) ekgpVar.get(strNextString2));
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 1:
                                                        ekfw ekfwVar = new ekfw();
                                                        jsonReader.beginArray();
                                                        while (jsonReader.hasNext()) {
                                                            jsonReader.beginObject();
                                                            ContentValues contentValues4 = new ContentValues(ecpk.e);
                                                            while (jsonReader.hasNext()) {
                                                                String strNextName2 = jsonReader.nextName();
                                                                int iHashCode = strNextName2.hashCode();
                                                                if (iHashCode != -1147692044) {
                                                                    if (iHashCode != 3575610) {
                                                                        i17 = (iHashCode == 739074380 && strNextName2.equals("charset")) ? 1 : i8;
                                                                    } else if (strNextName2.equals(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE)) {
                                                                        i17 = i6;
                                                                    }
                                                                } else if (strNextName2.equals("address")) {
                                                                    i17 = 2;
                                                                }
                                                                if (i17 == 0 || i17 == 1) {
                                                                    contentValues4.put(strNextName2, Integer.valueOf(jsonReader.nextInt()));
                                                                } else if (i17 != 2) {
                                                                    jsonReader.skipValue();
                                                                } else {
                                                                    contentValues4.put(strNextName2, jsonReader.nextString());
                                                                }
                                                            }
                                                            jsonReader.endObject();
                                                            if (contentValues4.containsKey("address")) {
                                                                ekfwVar.h(contentValues4);
                                                            }
                                                        }
                                                        jsonReader.endArray();
                                                        ecosVar.b(ekfwVar.g());
                                                        break;
                                                    case 2:
                                                        ekfw ekfwVar2 = new ekfw();
                                                        jsonReader.beginArray();
                                                        while (jsonReader.hasNext()) {
                                                            jsonReader.beginObject();
                                                            ContentValues contentValues5 = new ContentValues(ecpk.f);
                                                            while (jsonReader.hasNext()) {
                                                                String strNextName3 = jsonReader.nextName();
                                                                int iHashCode2 = strNextName3.hashCode();
                                                                if (iHashCode2 != -734768633) {
                                                                    i18 = (iHashCode2 == -196041627 && strNextName3.equals("mime_type")) ? i6 : i8;
                                                                } else if (strNextName3.equals("filename")) {
                                                                    i18 = 1;
                                                                }
                                                                if (i18 == 0 || i18 == 1) {
                                                                    contentValues5.put(strNextName3, jsonReader.nextString());
                                                                } else {
                                                                    jsonReader.skipValue();
                                                                }
                                                            }
                                                            jsonReader.endObject();
                                                            if (contentValues5.containsKey("filename")) {
                                                                ekfwVar2.h(contentValues5);
                                                            }
                                                        }
                                                        jsonReader.endArray();
                                                        ecosVar.c(ekfwVar2.g());
                                                        break;
                                                    case 3:
                                                        ecosVar.d = jsonReader.nextString();
                                                        break;
                                                    case 4:
                                                        strNextString = jsonReader.nextString();
                                                        break;
                                                    case 5:
                                                        iNextInt = jsonReader.nextInt();
                                                        break;
                                                    case 6:
                                                        ecpl ecplVar = ((ecpk) ecpiVar2).h;
                                                        ArraySet arraySet = new ArraySet();
                                                        jsonReader.beginArray();
                                                        while (jsonReader.hasNext()) {
                                                            arraySet.add(jsonReader.nextString());
                                                        }
                                                        jsonReader.endArray();
                                                        long jA = ecplVar.a(arraySet);
                                                        ecosVar.a().put("thread_id", Long.valueOf(jA));
                                                        j2 = jA;
                                                        break;
                                                    case 7:
                                                        i11 = jsonReader.nextBoolean() ? 1 : 0;
                                                        break;
                                                    case 8:
                                                    case 9:
                                                    case 10:
                                                    case 11:
                                                    case 12:
                                                    case 13:
                                                    case 14:
                                                    case 15:
                                                    case 16:
                                                    case 17:
                                                        ecosVar.a().put(strNextName, jsonReader.nextString());
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                                i10 = i23;
                                                it = it2;
                                                i5 = i7;
                                                ecpiVar = ecpiVar2;
                                                jsonReader2 = jsonReader;
                                            } catch (Throwable th10) {
                                                th2 = th10;
                                                ecphVar82 = ecphVar;
                                            }
                                        } else {
                                            int i24 = i10;
                                            try {
                                                jsonReader.endObject();
                                                if (strNextString != null) {
                                                    ecosVar.e = new ecou(strNextString, iNextInt);
                                                }
                                                ContentValues contentValuesA = ecosVar.a();
                                                String str5 = strNextString;
                                                ekgb ekgbVar3 = ecosVar.c;
                                                if (ekgbVar3 == null) {
                                                    throw new IllegalStateException("Property \"attachments\" has not been set");
                                                }
                                                contentValuesA.put("text_only", Integer.valueOf((!ekgbVar3.isEmpty() || str5 == null) ? i6 : 1));
                                                if (ecosVar.a().get("sub") != null && ecosVar.a().get("sub_cs") == null) {
                                                    ecosVar.a().put("sub_cs", (Integer) 106);
                                                }
                                                if (j2 >= j && i11 != 0) {
                                                    ContentValues contentValues6 = new ContentValues(1);
                                                    contentValues6.put("archived", (Integer) 1);
                                                    if (((ecpk) ecpiVar2).g.update(Telephony.Threads.CONTENT_URI, contentValues6, "_id=?", new String[]{Long.toString(j2)}) != 1) {
                                                        Log.e(ecpk.a, "archiveThread: failed to update database");
                                                    }
                                                }
                                                ContentValues contentValues7 = ecosVar.a;
                                                if (contentValues7 != null && (ekgbVar = ecosVar.b) != null && (ekgbVar2 = ecosVar.c) != null) {
                                                    ecot ecotVar = new ecot(contentValues7, ekgbVar, ekgbVar2, ecosVar.d, ecosVar.e);
                                                    Locale locale = Locale.US;
                                                    Long asLong = ecotVar.a.getAsLong("date");
                                                    Object[] objArr = new Object[2];
                                                    objArr[i6] = "date";
                                                    objArr[1] = asLong;
                                                    String str6 = String.format(locale, "%s = %d", objArr);
                                                    ContentResolver contentResolver4 = ((ecpk) ecpiVar2).g;
                                                    Cursor cursorQuery = contentResolver4.query(Telephony.Mms.CONTENT_URI, ecpk.c, str6, null, null);
                                                    try {
                                                        try {
                                                            if (cursorQuery != null) {
                                                                try {
                                                                    if (cursorQuery.moveToFirst()) {
                                                                        int i25 = i6;
                                                                        while (true) {
                                                                            ContentResolver contentResolver5 = contentResolver4;
                                                                            Cursor cursorQuery2 = contentResolver5.query(Telephony.Mms.CONTENT_URI.buildUpon().appendPath(String.valueOf(cursorQuery.getInt(i25))).appendPath("part").build(), ecpk.b, "ct=?", new String[]{"text/plain"}, "_id ASC");
                                                                            contentResolver = contentResolver5;
                                                                            if (cursorQuery2 != null) {
                                                                                try {
                                                                                    if (cursorQuery2.moveToFirst()) {
                                                                                        i15 = 0;
                                                                                        sb = null;
                                                                                        do {
                                                                                            String string = cursorQuery2.getString(0);
                                                                                            if (string != null) {
                                                                                                if (sb == null) {
                                                                                                    sb = new StringBuilder();
                                                                                                }
                                                                                                sb.append(string);
                                                                                                i15 = cursorQuery2.getInt(1);
                                                                                            }
                                                                                        } while (cursorQuery2.moveToNext());
                                                                                    } else {
                                                                                        i15 = 0;
                                                                                        sb = null;
                                                                                    }
                                                                                    if (cursorQuery2 != null) {
                                                                                        cursorQuery2.close();
                                                                                    }
                                                                                    ecou ecouVar = sb == null ? null : new ecou(sb.toString(), i15);
                                                                                    if (ecouVar != null && ecouVar.equals(ecotVar.e)) {
                                                                                        try {
                                                                                            cursorQuery.close();
                                                                                            i2 = i8;
                                                                                            i10 = i24;
                                                                                            it = it2;
                                                                                            i5 = i7;
                                                                                            ecpiVar = ecpiVar2;
                                                                                            jsonReader2 = jsonReader;
                                                                                            i3 = 0;
                                                                                        } catch (Throwable th11) {
                                                                                            th2 = th11;
                                                                                            ecphVar7 = ecphVar;
                                                                                            i6 = 0;
                                                                                            ecphVar82 = ecphVar7;
                                                                                            jsonReader.close();
                                                                                            throw th2;
                                                                                        }
                                                                                    } else if (cursorQuery.moveToNext()) {
                                                                                        contentResolver4 = contentResolver;
                                                                                        i25 = 0;
                                                                                    }
                                                                                } finally {
                                                                                }
                                                                            }
                                                                        }
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        long epochMilli = Instant.now().toEpochMilli();
                                                                        uriBuild = Telephony.Mms.CONTENT_URI.buildUpon().appendPath(String.valueOf(epochMilli)).appendPath("part").build();
                                                                        String str7 = String.format(Locale.US, "text.%06d.txt", 0);
                                                                        contentValues = new ContentValues(7);
                                                                        Long lValueOf = Long.valueOf(epochMilli);
                                                                        contentValues.put("mid", lValueOf);
                                                                        contentValues.put("seq", Integer.valueOf(i8));
                                                                        contentValues.put("ct", "application/smil");
                                                                        contentValues.put("name", "smil.xml");
                                                                        contentValues.put("cid", "<smil>");
                                                                        contentValues.put("cl", "smil.xml");
                                                                        str2 = ecotVar.d;
                                                                        if (TextUtils.isEmpty(str2)) {
                                                                            ecphVar6 = ecphVar;
                                                                            str3 = "filename";
                                                                        } else {
                                                                            ecph ecphVar9 = ecphVar;
                                                                            str3 = "filename";
                                                                            try {
                                                                                str2 = String.format("<smil><head><layout><root-layout/><region id=\"Text\" top=\"0\" left=\"0\" height=\"100%%\" width=\"100%%\"/></layout></head><body><par dur=\"5000ms\"><text src=\"%s\" region=\"Text\"/></par></body></smil>", str7);
                                                                                ecphVar6 = ecphVar9;
                                                                            } catch (Throwable th12) {
                                                                                th2 = th12;
                                                                                ecphVar7 = ecphVar9;
                                                                                i6 = 0;
                                                                                ecphVar82 = ecphVar7;
                                                                                jsonReader.close();
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                        contentValues.put(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, str2);
                                                                        if (contentResolver.insert(uriBuild, contentValues) != null) {
                                                                            Log.e(ecpk.a, "Could not insert SMIL part");
                                                                            i12 = 1;
                                                                        } else {
                                                                            i12 = 0;
                                                                        }
                                                                        ecpeVar = ecotVar.e;
                                                                        if (ecpeVar != null) {
                                                                            ContentValues contentValues8 = new ContentValues(8);
                                                                            contentValues8.put("mid", lValueOf);
                                                                            contentValues8.put("seq", (Integer) 0);
                                                                            contentValues8.put("ct", "text/plain");
                                                                            contentValues8.put("name", str7);
                                                                            contentValues8.put("cid", a.a(str7, "<", ">"));
                                                                            contentValues8.put("cl", str7);
                                                                            contentValues8.put("chset", Integer.valueOf(((ecou) ecpeVar).b));
                                                                            contentValues8.put(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, ((ecou) ecpeVar).a);
                                                                            if (contentResolver.insert(uriBuild, contentValues8) == null) {
                                                                                Log.e(ecpk.a, "Could not insert body part");
                                                                                i12 = 1;
                                                                            }
                                                                        }
                                                                        ekgb ekgbVar4 = ecotVar.c;
                                                                        size = ekgbVar4.size();
                                                                        i13 = 0;
                                                                        while (i13 < size) {
                                                                            ContentValues contentValues9 = (ContentValues) ekgbVar4.get(i13);
                                                                            String str8 = str3;
                                                                            String asString = contentValues9.getAsString(str8);
                                                                            if (asString == null) {
                                                                                Log.w(ecpk.a, "MMS attachment has no source file");
                                                                            } else {
                                                                                int i26 = i12;
                                                                                ContentValues contentValues10 = new ContentValues(6);
                                                                                contentValues10.put("mid", Long.valueOf(epochMilli));
                                                                                i6 = 0;
                                                                                try {
                                                                                    contentValues10.put("seq", (Integer) 0);
                                                                                    contentValues10.put("ct", contentValues9.getAsString("mime_type"));
                                                                                    contentValues10.put("cid", a.a(asString, "<", ">"));
                                                                                    contentValues10.put("cl", asString);
                                                                                    Uri uriInsert2 = contentResolver.insert(uriBuild, contentValues10);
                                                                                    if (uriInsert2 == null) {
                                                                                        Log.e(ecpk.a, "Could not insert attachment part");
                                                                                        i26 = 1;
                                                                                    }
                                                                                    try {
                                                                                        ecov ecovVar4 = ((ecpk) ecpiVar2).j;
                                                                                        try {
                                                                                            InputStream inputStreamOpenInputStream = ecovVar4.a.openInputStream(ecovVar4.d.buildUpon().appendEncodedPath(ecov.a(asString)).build());
                                                                                            try {
                                                                                                OutputStream outputStreamOpenOutputStream = ((ecpk) ecpiVar2).g.openOutputStream(uriInsert2);
                                                                                                try {
                                                                                                    elec.a(inputStreamOpenInputStream, outputStreamOpenOutputStream);
                                                                                                    if (outputStreamOpenOutputStream != null) {
                                                                                                        outputStreamOpenOutputStream.close();
                                                                                                    }
                                                                                                    if (inputStreamOpenInputStream != null) {
                                                                                                        inputStreamOpenInputStream.close();
                                                                                                    }
                                                                                                    i12 = i26;
                                                                                                } catch (Throwable th13) {
                                                                                                    if (outputStreamOpenOutputStream != null) {
                                                                                                        try {
                                                                                                            outputStreamOpenOutputStream.close();
                                                                                                        } catch (Throwable th14) {
                                                                                                            th13.addSuppressed(th14);
                                                                                                        }
                                                                                                    }
                                                                                                    throw th13;
                                                                                                }
                                                                                            } finally {
                                                                                            }
                                                                                        } catch (Throwable th15) {
                                                                                            throw new IOException("Unable to read attachment", th15);
                                                                                        }
                                                                                    } catch (Throwable th16) {
                                                                                        Log.e(ecpk.a, "Could not copy attachment data", th16);
                                                                                        i12 = 1;
                                                                                    }
                                                                                } catch (Throwable th17) {
                                                                                    th = th17;
                                                                                    th2 = th;
                                                                                    ecphVar82 = ecphVar6;
                                                                                    jsonReader.close();
                                                                                    throw th2;
                                                                                }
                                                                            }
                                                                            i13++;
                                                                            str3 = str8;
                                                                        }
                                                                        int i27 = i12;
                                                                        contentResolver2 = ((ecpk) ecpiVar2).g;
                                                                        uriInsert = contentResolver2.insert(Telephony.Mms.CONTENT_URI, ecotVar.a);
                                                                        if (uriInsert == null) {
                                                                            Log.e(ecpk.a, "Could not insert mms");
                                                                            i27 = 1;
                                                                        }
                                                                        long id = ContentUris.parseId(uriInsert);
                                                                        contentValues2 = new ContentValues(1);
                                                                        contentValues2.put("mid", Long.valueOf(id));
                                                                        if (contentResolver2.update(uriBuild, contentValues2, null, null) <= 0) {
                                                                            Log.e(ecpk.a, "Could not update parts with the right mms id.");
                                                                            i27 = 1;
                                                                        }
                                                                        Uri uriWithAppendedPath = Uri.withAppendedPath(uriInsert, "addr");
                                                                        ekgb ekgbVar5 = ecotVar.b;
                                                                        size2 = ekgbVar5.size();
                                                                        for (i14 = 0; i14 < size2; i14++) {
                                                                            ContentValues contentValues11 = new ContentValues((ContentValues) ekgbVar5.get(i14));
                                                                            contentValues11.put("msg_id", Long.valueOf(id));
                                                                            if (contentResolver2.insert(uriWithAppendedPath, contentValues11) == null) {
                                                                                Log.e(ecpk.a, "Could not insert addresses into addr");
                                                                                i27 = 1;
                                                                            }
                                                                        }
                                                                        i10 = i24 | i27;
                                                                        ecphVar = ecphVar6;
                                                                        i2 = i8;
                                                                        i3 = 0;
                                                                        it = it2;
                                                                        i5 = i7;
                                                                        ecpiVar = ecpiVar2;
                                                                        jsonReader2 = jsonReader;
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                            contentValues.put(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, str2);
                                                            if (contentResolver.insert(uriBuild, contentValues) != null) {
                                                            }
                                                            ecpeVar = ecotVar.e;
                                                            if (ecpeVar != null) {
                                                            }
                                                            ekgb ekgbVar42 = ecotVar.c;
                                                            size = ekgbVar42.size();
                                                            i13 = 0;
                                                            while (i13 < size) {
                                                            }
                                                            int i272 = i12;
                                                            contentResolver2 = ((ecpk) ecpiVar2).g;
                                                            uriInsert = contentResolver2.insert(Telephony.Mms.CONTENT_URI, ecotVar.a);
                                                            if (uriInsert == null) {
                                                            }
                                                            long id2 = ContentUris.parseId(uriInsert);
                                                            contentValues2 = new ContentValues(1);
                                                            contentValues2.put("mid", Long.valueOf(id2));
                                                            if (contentResolver2.update(uriBuild, contentValues2, null, null) <= 0) {
                                                            }
                                                            Uri uriWithAppendedPath2 = Uri.withAppendedPath(uriInsert, "addr");
                                                            ekgb ekgbVar52 = ecotVar.b;
                                                            size2 = ekgbVar52.size();
                                                            while (i14 < size2) {
                                                            }
                                                            i10 = i24 | i272;
                                                            ecphVar = ecphVar6;
                                                            i2 = i8;
                                                            i3 = 0;
                                                            it = it2;
                                                            i5 = i7;
                                                            ecpiVar = ecpiVar2;
                                                            jsonReader2 = jsonReader;
                                                        } catch (Throwable th18) {
                                                            th = th18;
                                                            ecphVar6 = ecphVar6;
                                                            i6 = 0;
                                                            th2 = th;
                                                            ecphVar82 = ecphVar6;
                                                            jsonReader.close();
                                                            throw th2;
                                                        }
                                                        long epochMilli2 = Instant.now().toEpochMilli();
                                                        uriBuild = Telephony.Mms.CONTENT_URI.buildUpon().appendPath(String.valueOf(epochMilli2)).appendPath("part").build();
                                                        String str72 = String.format(Locale.US, "text.%06d.txt", 0);
                                                        contentValues = new ContentValues(7);
                                                        Long lValueOf2 = Long.valueOf(epochMilli2);
                                                        contentValues.put("mid", lValueOf2);
                                                        contentValues.put("seq", Integer.valueOf(i8));
                                                        contentValues.put("ct", "application/smil");
                                                        contentValues.put("name", "smil.xml");
                                                        contentValues.put("cid", "<smil>");
                                                        contentValues.put("cl", "smil.xml");
                                                        str2 = ecotVar.d;
                                                        if (TextUtils.isEmpty(str2)) {
                                                        }
                                                    } catch (Throwable th19) {
                                                        th = th19;
                                                        ecphVar6 = ecphVar;
                                                    }
                                                    contentResolver = contentResolver4;
                                                    if (cursorQuery != null) {
                                                    }
                                                }
                                                StringBuilder sb2 = new StringBuilder();
                                                if (ecosVar.a == null) {
                                                    sb2.append(" values");
                                                }
                                                if (ecosVar.b == null) {
                                                    sb2.append(" addresses");
                                                }
                                                if (ecosVar.c == null) {
                                                    sb2.append(" attachments");
                                                }
                                                throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                            } catch (Throwable th20) {
                                                th = th20;
                                                ecphVar6 = ecphVar;
                                            }
                                        }
                                        jsonReader.close();
                                        throw th2;
                                    }
                                }
                                it2 = it;
                                ecphVar82 = ecphVar;
                                i6 = i3;
                                i7 = i5;
                                int i28 = i10;
                                i8 = i2;
                                try {
                                    jsonReader2.close();
                                    i9 = i28;
                                    ecphVar4 = ecphVar82;
                                } catch (IOException e3) {
                                    e = e3;
                                    Log.e(ecpk.a, "Malformed backup file", e);
                                    i9 = 1;
                                    ecphVar4 = ecphVar82;
                                    i5 = i7 | i9;
                                    if (i5 == 0) {
                                    }
                                    ecphVar = ecphVar5;
                                    i2 = i8;
                                    i3 = i6;
                                    it = it2;
                                    ecphVar82 = ecphVar4;
                                }
                                i5 = i7 | i9;
                                if (i5 == 0) {
                                    ecphVar5 = ecphVar4;
                                    if (!m347$r8$lambda$oufppheGWGrvCnxmYwl0kdQKQ(ecphVar5.c.a)) {
                                        return 2;
                                    }
                                } else {
                                    ecphVar5 = ecphVar4;
                                }
                                ecphVar = ecphVar5;
                                i2 = i8;
                                i3 = i6;
                                it = it2;
                                ecphVar82 = ecphVar4;
                            } catch (Throwable th21) {
                                throw new IOException("Unable to read backup file", th21);
                            }
                        }
                        int i192 = i3;
                        if (i5 != 0) {
                            return i192;
                        }
                        return 1;
                    } catch (Throwable th22) {
                        i = 1;
                        th = th22;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    i = 1;
                }
            } catch (IOException e4) {
                e = e4;
                i = 1;
            }
        }
    }
}
