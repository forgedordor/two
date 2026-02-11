package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import io.grpc.Status;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcph implements Runnable {
    final /* synthetic */ fcpj b;
    final fcqx c;
    private final fcpm d = new fcpm(Level.FINE, fcpj.class);
    boolean a = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcph(fcpj fcpjVar, fcqx fcqxVar) {
        this.b = fcpjVar;
        this.c = fcqxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(15:436|181|(1:183)|184|(2:186|(13:188|(1:190)|478|(1:192)|196|(1:198)|199|(1:201)|409|202|(1:207)|208|209)(3:462|193|194))|195|196|(0)|199|(0)|409|202|(0)|208|209) */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x035d, code lost:
    
        throw defpackage.fcqz.c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", java.lang.Integer.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0418, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0419, code lost:
    
        r9.a.a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0234 A[Catch: all -> 0x0739, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x0739, blocks: (B:4:0x0014, B:5:0x0016, B:6:0x001d, B:8:0x0026, B:10:0x0047, B:13:0x0065, B:14:0x0068, B:364:0x06ff, B:366:0x0705, B:16:0x0070, B:18:0x007b, B:19:0x0084, B:33:0x00b6, B:37:0x00c5, B:38:0x00c6, B:39:0x00ce, B:40:0x00cf, B:41:0x00dd, B:44:0x00e2, B:46:0x00f2, B:48:0x00f6, B:49:0x00fb, B:51:0x0104, B:53:0x0127, B:54:0x012e, B:59:0x013e, B:62:0x0145, B:64:0x016d, B:66:0x0179, B:67:0x0181, B:63:0x016b, B:68:0x0188, B:69:0x0196, B:70:0x0197, B:71:0x019f, B:72:0x01a0, B:73:0x01ae, B:78:0x01cf, B:79:0x01d3, B:85:0x01de, B:100:0x0234, B:107:0x024a, B:108:0x0252, B:110:0x0258, B:114:0x0275, B:120:0x027e, B:123:0x0284, B:124:0x028e, B:125:0x028f, B:126:0x029f, B:128:0x02a2, B:130:0x02a6, B:132:0x02ae, B:134:0x02c7, B:135:0x02fc, B:136:0x0300, B:142:0x030d, B:143:0x030e, B:144:0x0317, B:146:0x031a, B:150:0x0322, B:151:0x032b, B:152:0x032c, B:154:0x0330, B:157:0x0339, B:158:0x0341, B:178:0x0380, B:164:0x034d, B:165:0x035d, B:177:0x037d, B:168:0x0361, B:169:0x036a, B:174:0x0372, B:175:0x037b, B:179:0x0383, B:180:0x038c, B:210:0x0429, B:212:0x042f, B:216:0x0440, B:217:0x0441, B:218:0x0451, B:219:0x0452, B:220:0x045b, B:223:0x0460, B:225:0x046a, B:227:0x0481, B:232:0x048f, B:233:0x0493, B:245:0x04be, B:246:0x04bf, B:247:0x04cf, B:248:0x04d0, B:249:0x04d9, B:250:0x04da, B:251:0x04ea, B:255:0x04f0, B:256:0x04f5, B:257:0x04fe, B:258:0x04ff, B:259:0x050f, B:261:0x0512, B:263:0x0518, B:265:0x0520, B:267:0x0524, B:268:0x0529, B:270:0x053a, B:274:0x056a, B:275:0x0574, B:278:0x057f, B:280:0x0585, B:281:0x059f, B:283:0x05a8, B:286:0x05b5, B:287:0x05d0, B:288:0x05d2, B:305:0x0630, B:309:0x063f, B:310:0x0640, B:311:0x0649, B:312:0x064a, B:314:0x0650, B:316:0x0654, B:318:0x065c, B:322:0x066f, B:323:0x067d, B:327:0x068d, B:329:0x0693, B:333:0x069d, B:344:0x06c9, B:346:0x06d9, B:349:0x06e4, B:353:0x06e9, B:354:0x06ea, B:337:0x06a3, B:338:0x06a4, B:339:0x06b0, B:340:0x06c2, B:358:0x06f1, B:361:0x06f4, B:362:0x06f5, B:363:0x06fe, B:367:0x070a, B:368:0x071a, B:369:0x071b, B:370:0x071f, B:374:0x0725, B:375:0x072d, B:379:0x0738, B:330:0x0694, B:331:0x069b, B:21:0x0087, B:22:0x008d, B:24:0x0090, B:26:0x009e, B:31:0x00b3, B:27:0x00ab, B:347:0x06da, B:348:0x06e3, B:137:0x0301, B:138:0x0308, B:342:0x06c5, B:343:0x06c8, B:324:0x067e, B:325:0x068a, B:101:0x0235, B:103:0x0239, B:105:0x023c, B:106:0x0249, B:371:0x0720, B:372:0x0722, B:234:0x0494, B:236:0x04a2, B:238:0x04ac, B:240:0x04b1, B:239:0x04af, B:241:0x04b9, B:80:0x01d4, B:81:0x01d9, B:289:0x05d3, B:291:0x05e1, B:293:0x05e7, B:303:0x062d, B:296:0x05f2, B:298:0x05fa, B:299:0x0609, B:301:0x061a, B:302:0x0621, B:181:0x038d, B:183:0x0393, B:184:0x0399, B:186:0x039f, B:188:0x03a7, B:190:0x03b7, B:196:0x03d0, B:198:0x03d4, B:199:0x03e5, B:201:0x03ef, B:202:0x0404, B:207:0x0420, B:208:0x0425, B:209:0x0428, B:205:0x0419, B:193:0x03c3, B:194:0x03ce), top: B:429:0x0014, inners: #0, #4, #6, #7, #9, #10, #11, #12, #17, #18, #19, #20, #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03d4 A[Catch: all -> 0x043e, TryCatch #20 {, blocks: (B:181:0x038d, B:183:0x0393, B:184:0x0399, B:186:0x039f, B:188:0x03a7, B:190:0x03b7, B:196:0x03d0, B:198:0x03d4, B:199:0x03e5, B:201:0x03ef, B:202:0x0404, B:207:0x0420, B:208:0x0425, B:209:0x0428, B:205:0x0419, B:193:0x03c3, B:194:0x03ce), top: B:436:0x038d, outer: #16, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ef A[Catch: all -> 0x043e, TRY_LEAVE, TryCatch #20 {, blocks: (B:181:0x038d, B:183:0x0393, B:184:0x0399, B:186:0x039f, B:188:0x03a7, B:190:0x03b7, B:196:0x03d0, B:198:0x03d4, B:199:0x03e5, B:201:0x03ef, B:202:0x0404, B:207:0x0420, B:208:0x0425, B:209:0x0428, B:205:0x0419, B:193:0x03c3, B:194:0x03ce), top: B:436:0x038d, outer: #16, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0420 A[Catch: all -> 0x043e, TryCatch #20 {, blocks: (B:181:0x038d, B:183:0x0393, B:184:0x0399, B:186:0x039f, B:188:0x03a7, B:190:0x03b7, B:196:0x03d0, B:198:0x03d4, B:199:0x03e5, B:201:0x03ef, B:202:0x0404, B:207:0x0420, B:208:0x0425, B:209:0x0428, B:205:0x0419, B:193:0x03c3, B:194:0x03ce), top: B:436:0x038d, outer: #16, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6 A[Catch: all -> 0x0739, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x0739, blocks: (B:4:0x0014, B:5:0x0016, B:6:0x001d, B:8:0x0026, B:10:0x0047, B:13:0x0065, B:14:0x0068, B:364:0x06ff, B:366:0x0705, B:16:0x0070, B:18:0x007b, B:19:0x0084, B:33:0x00b6, B:37:0x00c5, B:38:0x00c6, B:39:0x00ce, B:40:0x00cf, B:41:0x00dd, B:44:0x00e2, B:46:0x00f2, B:48:0x00f6, B:49:0x00fb, B:51:0x0104, B:53:0x0127, B:54:0x012e, B:59:0x013e, B:62:0x0145, B:64:0x016d, B:66:0x0179, B:67:0x0181, B:63:0x016b, B:68:0x0188, B:69:0x0196, B:70:0x0197, B:71:0x019f, B:72:0x01a0, B:73:0x01ae, B:78:0x01cf, B:79:0x01d3, B:85:0x01de, B:100:0x0234, B:107:0x024a, B:108:0x0252, B:110:0x0258, B:114:0x0275, B:120:0x027e, B:123:0x0284, B:124:0x028e, B:125:0x028f, B:126:0x029f, B:128:0x02a2, B:130:0x02a6, B:132:0x02ae, B:134:0x02c7, B:135:0x02fc, B:136:0x0300, B:142:0x030d, B:143:0x030e, B:144:0x0317, B:146:0x031a, B:150:0x0322, B:151:0x032b, B:152:0x032c, B:154:0x0330, B:157:0x0339, B:158:0x0341, B:178:0x0380, B:164:0x034d, B:165:0x035d, B:177:0x037d, B:168:0x0361, B:169:0x036a, B:174:0x0372, B:175:0x037b, B:179:0x0383, B:180:0x038c, B:210:0x0429, B:212:0x042f, B:216:0x0440, B:217:0x0441, B:218:0x0451, B:219:0x0452, B:220:0x045b, B:223:0x0460, B:225:0x046a, B:227:0x0481, B:232:0x048f, B:233:0x0493, B:245:0x04be, B:246:0x04bf, B:247:0x04cf, B:248:0x04d0, B:249:0x04d9, B:250:0x04da, B:251:0x04ea, B:255:0x04f0, B:256:0x04f5, B:257:0x04fe, B:258:0x04ff, B:259:0x050f, B:261:0x0512, B:263:0x0518, B:265:0x0520, B:267:0x0524, B:268:0x0529, B:270:0x053a, B:274:0x056a, B:275:0x0574, B:278:0x057f, B:280:0x0585, B:281:0x059f, B:283:0x05a8, B:286:0x05b5, B:287:0x05d0, B:288:0x05d2, B:305:0x0630, B:309:0x063f, B:310:0x0640, B:311:0x0649, B:312:0x064a, B:314:0x0650, B:316:0x0654, B:318:0x065c, B:322:0x066f, B:323:0x067d, B:327:0x068d, B:329:0x0693, B:333:0x069d, B:344:0x06c9, B:346:0x06d9, B:349:0x06e4, B:353:0x06e9, B:354:0x06ea, B:337:0x06a3, B:338:0x06a4, B:339:0x06b0, B:340:0x06c2, B:358:0x06f1, B:361:0x06f4, B:362:0x06f5, B:363:0x06fe, B:367:0x070a, B:368:0x071a, B:369:0x071b, B:370:0x071f, B:374:0x0725, B:375:0x072d, B:379:0x0738, B:330:0x0694, B:331:0x069b, B:21:0x0087, B:22:0x008d, B:24:0x0090, B:26:0x009e, B:31:0x00b3, B:27:0x00ab, B:347:0x06da, B:348:0x06e3, B:137:0x0301, B:138:0x0308, B:342:0x06c5, B:343:0x06c8, B:324:0x067e, B:325:0x068a, B:101:0x0235, B:103:0x0239, B:105:0x023c, B:106:0x0249, B:371:0x0720, B:372:0x0722, B:234:0x0494, B:236:0x04a2, B:238:0x04ac, B:240:0x04b1, B:239:0x04af, B:241:0x04b9, B:80:0x01d4, B:81:0x01d9, B:289:0x05d3, B:291:0x05e1, B:293:0x05e7, B:303:0x062d, B:296:0x05f2, B:298:0x05fa, B:299:0x0609, B:301:0x061a, B:302:0x0621, B:181:0x038d, B:183:0x0393, B:184:0x0399, B:186:0x039f, B:188:0x03a7, B:190:0x03b7, B:196:0x03d0, B:198:0x03d4, B:199:0x03e5, B:201:0x03ef, B:202:0x0404, B:207:0x0420, B:208:0x0425, B:209:0x0428, B:205:0x0419, B:193:0x03c3, B:194:0x03ce), top: B:429:0x0014, inners: #0, #4, #6, #7, #9, #10, #11, #12, #17, #18, #19, #20, #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0705 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:426:? -> B:115:0x0276). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        fcpb fcpbVar;
        boolean z;
        fcpm fcpmVar;
        Object obj;
        fcfk fcfkVar;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (true) {
            try {
                fcqx fcqxVar = this.c;
                try {
                    fffb fffbVar = fcqxVar.a;
                    fffbVar.C(9L);
                    int iB = fcqz.b(fffbVar);
                    boolean z2 = true;
                    if (iB > 16384) {
                        throw fcqz.c("FRAME_SIZE_ERROR: %s", Integer.valueOf(iB));
                    }
                    int iD = fffbVar.d() & 255;
                    int iD2 = fffbVar.d() & 255;
                    int iF = fffbVar.f() & Alert.DURATION_SHOW_INDEFINITELY;
                    Logger logger = fcqz.a;
                    byte b = (byte) iD2;
                    byte b2 = (byte) iD;
                    if (logger.isLoggable(Level.FINE)) {
                        i = Integer.MAX_VALUE;
                        logger.logp(Level.FINE, "io.grpc.okhttp.internal.framed.Http2$Reader", "nextFrame", fcqw.a(true, iF, iB, b2, b));
                    } else {
                        i = Integer.MAX_VALUE;
                    }
                    Status statusWithDescription = null;
                    switch (b2) {
                        case 0:
                            int i2 = b & 1;
                            if ((b & 32) != 0) {
                                throw fcqz.c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                            }
                            int iD3 = (b & 8) != 0 ? fffbVar.d() & 255 : 0;
                            int iA = fcqz.a(iB, b, (short) iD3);
                            fcpm fcpmVar2 = this.d;
                            ffez ffezVar = ((fffv) fffbVar).b;
                            boolean z3 = 1 == i2;
                            fcpmVar2.b(1, iF, ffezVar, iA, z3);
                            boolean z4 = z3;
                            fcpj fcpjVar = this.b;
                            Object obj2 = fcpjVar.m;
                            synchronized (obj2) {
                                fcpbVar = (fcpb) fcpjVar.n.get(Integer.valueOf(iF));
                            }
                            if (fcpbVar != null) {
                                long j = iA;
                                fffbVar.C(j);
                                ffez ffezVar2 = new ffez();
                                ffezVar2.hO(ffezVar, j);
                                fcpa fcpaVar = fcpbVar.f;
                                fcss fcssVar = fcpaVar.v;
                                int i3 = fcsr.a;
                                synchronized (obj2) {
                                    fcpaVar.s(ffezVar2, z4, iB - iA);
                                }
                            } else if (fcpjVar.p(iF)) {
                                synchronized (obj2) {
                                    fcpjVar.k.f(iF, fcqp.STREAM_CLOSED);
                                }
                                fffbVar.D(iA);
                            } else {
                                fcpjVar.j(fcqp.PROTOCOL_ERROR, a.g(iF, "Received data for unknown stream: "));
                                fffbVar.D(iD3);
                                fcfkVar = this.b.C;
                                if (fcfkVar != null) {
                                    fcfkVar.a();
                                }
                            }
                            int i4 = fcpjVar.p + iB;
                            fcpjVar.p = i4;
                            if (i4 >= fcpjVar.i * 0.5f) {
                                synchronized (obj2) {
                                    fcpjVar.k.h(0, fcpjVar.p);
                                }
                                fcpjVar.p = 0;
                            }
                            fffbVar.D(iD3);
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                        case 1:
                            if (iF == 0) {
                                throw fcqz.c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                            }
                            int i5 = b & 1;
                            int iD4 = (b & 8) != 0 ? fffbVar.d() & 255 : 0;
                            if ((b & 32) != 0) {
                                fcqxVar.b();
                                iB -= 5;
                            }
                            short s = (short) iD4;
                            List listA = fcqxVar.a(fcqz.a(iB, b, s), s, b, iF);
                            fcpm fcpmVar3 = this.d;
                            if (fcpmVar3.a()) {
                                Logger logger2 = fcpmVar3.a;
                                Level level = fcpmVar3.b;
                                String string = listA.toString();
                                StringBuilder sb = new StringBuilder();
                                sb.append("INBOUND");
                                sb.append(" HEADERS: streamId=");
                                sb.append(iF);
                                sb.append(" headers=");
                                sb.append(string);
                                sb.append(" endStream=");
                                sb.append(1 == i5);
                                logger2.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logHeaders", sb.toString());
                            }
                            fcpj fcpjVar2 = this.b;
                            int i6 = fcpjVar2.H;
                            if (i6 != i) {
                                long jB = 0;
                                for (int i7 = 0; i7 < listA.size(); i7++) {
                                    fcqr fcqrVar = (fcqr) listA.get(i7);
                                    jB += fcqrVar.f.b() + 32 + fcqrVar.g.b();
                                }
                                int iMin = (int) Math.min(jB, 2147483647L);
                                if (iMin > i6) {
                                    statusWithDescription = Status.k.withDescription(String.format(Locale.US, "Response %s metadata larger than %d: %d", 1 != i5 ? BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.HEADER : "trailer", Integer.valueOf(i6), Integer.valueOf(iMin)));
                                }
                            }
                            synchronized (fcpjVar2.m) {
                                fcpb fcpbVar2 = (fcpb) fcpjVar2.n.get(Integer.valueOf(iF));
                                if (fcpbVar2 == null) {
                                    if (fcpjVar2.p(iF)) {
                                        fcpjVar2.k.f(iF, fcqp.STREAM_CLOSED);
                                    }
                                } else if (statusWithDescription == null) {
                                    fcpa fcpaVar2 = fcpbVar2.f;
                                    fcss fcssVar2 = fcpaVar2.v;
                                    int i8 = fcsr.a;
                                    if (i5 != 0) {
                                        byte[][] bArrA = fcpy.a(listA);
                                        Charset charset = fbpp.a;
                                        fcpaVar2.q(new fbrg(bArrA));
                                    } else {
                                        byte[][] bArrA2 = fcpy.a(listA);
                                        Charset charset2 = fbpp.a;
                                        fcpaVar2.p(new fbrg(bArrA2));
                                    }
                                } else {
                                    if (i5 == 0) {
                                        fcpjVar2.k.f(iF, fcqp.CANCEL);
                                    }
                                    fcpbVar2.f.j(statusWithDescription, false, new fbrg());
                                }
                                z2 = false;
                            }
                            if (z2) {
                                fcpjVar2.j(fcqp.PROTOCOL_ERROR, a.g(iF, "Received header for unknown stream: "));
                            }
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                        case 2:
                            if (iB != 5) {
                                throw fcqz.c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iB));
                            }
                            if (iF == 0) {
                                throw fcqz.c("TYPE_PRIORITY streamId == 0", new Object[0]);
                            }
                            fcqxVar.b();
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                        case 3:
                            if (iB != 4) {
                                throw fcqz.c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iB));
                            }
                            if (iF == 0) {
                                throw fcqz.c("TYPE_RST_STREAM streamId == 0", new Object[0]);
                            }
                            int iF2 = fffbVar.f();
                            fcqp fcqpVarA = fcqp.a(iF2);
                            if (fcqpVarA == null) {
                                throw fcqz.c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iF2));
                            }
                            this.d.e(1, iF, fcqpVarA);
                            Status statusB = fcpj.f(fcqpVarA).b("Rst Stream");
                            boolean z5 = statusB.getCode() == Status.Code.CANCELLED || statusB.getCode() == Status.Code.DEADLINE_EXCEEDED;
                            fcpj fcpjVar3 = this.b;
                            synchronized (fcpjVar3.m) {
                                fcpb fcpbVar3 = (fcpb) fcpjVar3.n.get(Integer.valueOf(iF));
                                if (fcpbVar3 != null) {
                                    fcss fcssVar3 = fcpbVar3.f.v;
                                    int i9 = fcsr.a;
                                    fcpjVar3.h(iF, statusB, fcqpVarA == fcqp.REFUSED_STREAM ? fcao.REFUSED : fcao.PROCESSED, z5, null, null);
                                }
                            }
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                        case 4:
                            if (iF != 0) {
                                throw fcqz.c("TYPE_SETTINGS streamId != 0", new Object[0]);
                            }
                            if ((b & 1) != 0) {
                                if (iB != 0) {
                                    throw fcqz.c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                                }
                            } else {
                                if (iB % 6 != 0) {
                                    throw fcqz.c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iB));
                                }
                                fcrc fcrcVar = new fcrc();
                                int i10 = 0;
                                while (true) {
                                    short s2 = 7;
                                    if (i10 < iB) {
                                        short sZ = fffbVar.z();
                                        int iF3 = fffbVar.f();
                                        switch (sZ) {
                                            case 1:
                                            case 6:
                                                s2 = sZ;
                                                fcrcVar.d(s2, iF3);
                                                i10 += 6;
                                            case 2:
                                                if (iF3 != 0 && iF3 != 1) {
                                                    throw fcqz.c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                                }
                                                s2 = sZ;
                                                fcrcVar.d(s2, iF3);
                                                i10 += 6;
                                            case 3:
                                                s2 = 4;
                                                fcrcVar.d(s2, iF3);
                                                i10 += 6;
                                            case 4:
                                                if (iF3 < 0) {
                                                    throw fcqz.c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                                }
                                                fcrcVar.d(s2, iF3);
                                                i10 += 6;
                                            case 5:
                                                if (iF3 < 16384 || iF3 > 16777215) {
                                                    break;
                                                } else {
                                                    s2 = sZ;
                                                    fcrcVar.d(s2, iF3);
                                                    i10 += 6;
                                                }
                                                break;
                                            default:
                                                i10 += 6;
                                        }
                                    } else {
                                        this.d.f(1, fcrcVar);
                                        fcpj fcpjVar4 = this.b;
                                        synchronized (fcpjVar4.m) {
                                            if (fcrcVar.c(4)) {
                                                fcpjVar4.z = fcrcVar.a(4);
                                            }
                                            if (fcrcVar.c(7)) {
                                                int iA2 = fcrcVar.a(7);
                                                fcpx fcpxVar = fcpjVar4.l;
                                                if (iA2 < 0) {
                                                    throw new IllegalArgumentException(a.g(iA2, "Invalid initial window size: "));
                                                }
                                                int i11 = iA2 - fcpxVar.c;
                                                fcpxVar.c = iA2;
                                                for (fcpu fcpuVar : fcpxVar.a.s()) {
                                                    fcpuVar.f(i11);
                                                }
                                                z = i11 > 0;
                                                if (this.a) {
                                                    fchl fchlVar = fcpjVar4.j;
                                                    fbmw fbmwVar = fcpjVar4.r;
                                                    fchlVar.e();
                                                    fcpjVar4.r = fbmwVar;
                                                    fcpjVar4.j.b();
                                                    this.a = false;
                                                }
                                                fcoo fcooVar = fcpjVar4.k;
                                                fcpmVar = fcooVar.c;
                                                if (fcpmVar.a()) {
                                                    fcpmVar.a.logp(fcpmVar.b, "io.grpc.okhttp.OkHttpFrameLogger", "logSettingsAck", fcpk.a(2).concat(" SETTINGS: ack=true"));
                                                }
                                                fcqq fcqqVar = fcooVar.b;
                                                ((fcok) fcqqVar).a.h++;
                                                ((fcop) fcqqVar).b.a(fcrcVar);
                                                if (z) {
                                                    fcpjVar4.l.c();
                                                }
                                                fcpjVar4.r();
                                            }
                                            if (this.a) {
                                            }
                                            fcoo fcooVar2 = fcpjVar4.k;
                                            fcpmVar = fcooVar2.c;
                                            if (fcpmVar.a()) {
                                            }
                                            fcqq fcqqVar2 = fcooVar2.b;
                                            ((fcok) fcqqVar2).a.h++;
                                            ((fcop) fcqqVar2).b.a(fcrcVar);
                                            if (z) {
                                            }
                                            fcpjVar4.r();
                                        }
                                        if (fcrcVar.b() >= 0) {
                                            fcqs fcqsVar = fcqxVar.b;
                                            int iB2 = fcrcVar.b();
                                            fcqsVar.c = iB2;
                                            fcqsVar.d = iB2;
                                            fcqsVar.e();
                                        }
                                    }
                                }
                            }
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                        case 5:
                            if (iF == 0) {
                                throw fcqz.c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                            }
                            int iD5 = (b & 8) != 0 ? fffbVar.d() & 255 : 0;
                            int iF4 = fffbVar.f() & i;
                            short s3 = (short) iD5;
                            List listA2 = fcqxVar.a(fcqz.a(iB - 4, b, s3), s3, b, iF);
                            fcpm fcpmVar4 = this.d;
                            if (fcpmVar4.a()) {
                                fcpmVar4.a.logp(fcpmVar4.b, "io.grpc.okhttp.OkHttpFrameLogger", "logPushPromise", "INBOUND PUSH_PROMISE: streamId=" + iF + " promisedStreamId=" + iF4 + " headers=" + listA2.toString());
                            }
                            fcpj fcpjVar5 = this.b;
                            synchronized (fcpjVar5.m) {
                                fcpjVar5.k.f(iF, fcqp.PROTOCOL_ERROR);
                            }
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                        case 6:
                            if (iB != 8) {
                                throw fcqz.c("TYPE_PING length != 8: %s", Integer.valueOf(iB));
                            }
                            if (iF != 0) {
                                throw fcqz.c("TYPE_PING streamId != 0", new Object[0]);
                            }
                            try {
                                int iF5 = fffbVar.f();
                                int iF6 = fffbVar.f();
                                int i12 = b & 1;
                                long j2 = (iF5 << 32) | (iF6 & 4294967295L);
                                this.d.d(1, j2);
                                if (i12 == 0) {
                                    fcpj fcpjVar6 = this.b;
                                    synchronized (fcpjVar6.m) {
                                        fcpjVar6.k.e(true, iF5, iF6);
                                    }
                                } else {
                                    fcpj fcpjVar7 = this.b;
                                    Object obj3 = fcpjVar7.m;
                                    synchronized (obj3) {
                                        try {
                                            fcee fceeVar = fcpjVar7.t;
                                            try {
                                                if (fceeVar == null) {
                                                    obj = obj3;
                                                    fcpj.a.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", "Received unexpected ping ack. No ping outstanding");
                                                } else if (fceeVar.a == j2) {
                                                    fcpjVar7.t = null;
                                                    obj = obj3;
                                                    if (fceeVar != null) {
                                                        synchronized (fceeVar) {
                                                            if (!fceeVar.d) {
                                                                fceeVar.d = true;
                                                                fceeVar.b.a(TimeUnit.NANOSECONDS);
                                                                Map map = fceeVar.c;
                                                                fceeVar.c = null;
                                                                for (Map.Entry entry : map.entrySet()) {
                                                                    Executor executor = (Executor) entry.getValue();
                                                                    fcee.a(executor, new fcec());
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    obj = obj3;
                                                    fcpj.a.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(fcpjVar7.t.a), Long.valueOf(j2)));
                                                }
                                                if (fceeVar != null) {
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                throw th;
                                            }
                                            fceeVar = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj = obj3;
                                            throw th;
                                        }
                                    }
                                }
                                fcfkVar = this.b.C;
                                if (fcfkVar != null) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    this.b.l(0, fcqp.PROTOCOL_ERROR, Status.o.withDescription("error in frame handler").d(th));
                                    try {
                                        this.c.close();
                                    } catch (IOException e) {
                                        fcpj.a.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e);
                                    } catch (RuntimeException e2) {
                                        if (!"bio == null".equals(e2.getMessage())) {
                                            throw e2;
                                        }
                                    }
                                    this.b.j.d();
                                    Thread.currentThread().setName(name);
                                    return;
                                } catch (Throwable th4) {
                                    try {
                                        this.c.close();
                                    } catch (IOException e3) {
                                        fcpj.a.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e3);
                                    } catch (RuntimeException e4) {
                                        if (!"bio == null".equals(e4.getMessage())) {
                                            throw e4;
                                        }
                                    }
                                    this.b.j.d();
                                    Thread.currentThread().setName(name);
                                    throw th4;
                                }
                            }
                            break;
                        case 7:
                            if (iB < 8) {
                                throw fcqz.c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iB));
                            }
                            if (iF != 0) {
                                throw fcqz.c("TYPE_GOAWAY streamId != 0", new Object[0]);
                            }
                            int iF7 = fffbVar.f();
                            int iF8 = fffbVar.f();
                            int i13 = iB - 8;
                            fcqp fcqpVarA2 = fcqp.a(iF8);
                            if (fcqpVarA2 == null) {
                                throw fcqz.c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iF8));
                            }
                            fffd fffdVarV = fffd.a;
                            if (i13 > 0) {
                                fffdVarV = fffbVar.v(i13);
                            }
                            this.d.c(1, iF7, fcqpVarA2, fffdVarV);
                            if (fcqpVarA2 == fcqp.ENHANCE_YOUR_CALM) {
                                String strE = fffdVarV.e();
                                fcpj.a.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "goAway", String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, strE));
                                if ("too_many_pings".equals(strE)) {
                                    this.b.G.run();
                                }
                            }
                            long j3 = fcqpVarA2.s;
                            fcdw[] fcdwVarArr = fcdw.o;
                            fcdw fcdwVar = (j3 >= ((long) fcdwVarArr.length) || j3 < 0) ? null : fcdwVarArr[(int) j3];
                            Status statusB2 = (fcdwVar == null ? Status.fromCodeValue(fcdw.INTERNAL_ERROR.p.getCode().value()).withDescription("Unrecognized HTTP/2 error code: " + j3) : fcdwVar.p).b("Received Goaway");
                            if (fffdVarV.b() > 0) {
                                statusB2 = statusB2.b(fffdVarV.e());
                            }
                            this.b.l(iF7, null, statusB2);
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                        case 8:
                            if (iB != 4) {
                                throw fcqz.c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iB));
                            }
                            long jF = fffbVar.f() & 2147483647L;
                            if (jF == 0) {
                                throw fcqz.c("windowSizeIncrement was 0", new Object[0]);
                            }
                            this.d.g(1, iF, jF);
                            fcpj fcpjVar8 = this.b;
                            synchronized (fcpjVar8.m) {
                                if (iF == 0) {
                                    fcpjVar8.l.d(null, (int) jF);
                                } else {
                                    fcpb fcpbVar4 = (fcpb) fcpjVar8.n.get(Integer.valueOf(iF));
                                    if (fcpbVar4 != null) {
                                        fcpjVar8.l.d(fcpbVar4.f.f(), (int) jF);
                                    } else {
                                        if (!fcpjVar8.p(iF)) {
                                        }
                                        if (z2) {
                                            fcpjVar8.j(fcqp.PROTOCOL_ERROR, a.g(iF, "Received window_update for unknown stream: "));
                                        }
                                    }
                                    z2 = false;
                                    if (z2) {
                                    }
                                }
                            }
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                        default:
                            fffbVar.D(iB);
                            fcfkVar = this.b.C;
                            if (fcfkVar != null) {
                            }
                            break;
                    }
                } catch (IOException unused) {
                    fcpj fcpjVar9 = this.b;
                    synchronized (fcpjVar9.m) {
                        Status statusWithDescription2 = fcpjVar9.s;
                        if (statusWithDescription2 == null) {
                            statusWithDescription2 = Status.p.withDescription("End of stream or IOException");
                        }
                        this.b.l(0, fcqp.INTERNAL_ERROR, statusWithDescription2);
                        this.c.close();
                        this.b.j.d();
                        Thread.currentThread().setName(name);
                        return;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                this.b.l(0, fcqp.PROTOCOL_ERROR, Status.o.withDescription("error in frame handler").d(th));
                this.c.close();
                this.b.j.d();
                Thread.currentThread().setName(name);
                return;
            }
        }
    }
}
