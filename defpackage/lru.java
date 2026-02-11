package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.android.vcard.VCardConfig;
import com.android.vcard.VCardConstants;
import j$.util.DesugarCollections;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lru {
    private static final byte[] B;
    private static final byte[] C;
    private static final byte[] D;
    private static final byte[] E;
    private static final byte[] F;
    private static final byte[] G;
    private static final byte[] H;
    private static final byte[] I;
    private static final byte[] J;
    private static final byte[] K;
    private static final byte[] L;
    private static final byte[] M;
    private static final byte[] N;
    private static final byte[] O;
    private static final byte[] P;
    private static final byte[] Q;
    private static final lrr[] R;
    private static final lrr[] S;
    private static final lrr[] T;
    private static final lrr[] U;
    private static final lrr[] V;
    private static final lrr W;
    private static final lrr[] X;
    private static final lrr[] Y;
    private static final lrr[] Z;
    public static final boolean a = Log.isLoggable("ExifInterface", 3);
    private static final lrr[] aa;
    private static final lrr[] ab;
    private static final HashMap[] ac;
    private static final HashMap[] ad;
    private static final Set ae;
    private static final HashMap af;
    private static final Pattern ag;
    private static final Pattern ah;
    private static final Pattern ai;
    public static final int[] b;
    public static final int[] c;
    static final byte[] d;
    public static final byte[] e;
    public static final byte[] f;
    public static final SimpleDateFormat g;
    public static final SimpleDateFormat h;
    public static final String[] i;
    public static final int[] j;
    public static final byte[] k;
    static final lrr[][] l;
    public static final Charset m;
    public static final byte[] n;
    public static final byte[] o;
    public static final Pattern p;
    public boolean A;
    private AssetManager.AssetInputStream aj;
    private final HashMap[] ak;
    private final Set al;
    private ByteOrder am;
    private int an;
    private int ao;
    private int ap;
    private int aq;
    private int ar;
    public String q;
    public FileDescriptor r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public byte[] w;
    public int x;
    public int y;
    public lrq z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        b = new int[]{8, 8, 8};
        c = new int[]{8};
        d = new byte[]{-1, -40, -1};
        B = new byte[]{102, 116, 121, 112};
        C = new byte[]{109, 105, 102, 49};
        D = new byte[]{104, 101, 105, 99};
        E = new byte[]{97, 118, 105, 102};
        F = new byte[]{97, 118, 105, 115};
        G = new byte[]{79, 76, 89, 77, 80, 0};
        H = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        e = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        I = new byte[]{82, 73, 70, 70};
        J = new byte[]{87, 69, 66, 80};
        K = new byte[]{69, 88, 73, 70};
        L = new byte[]{-99, 1, 42};
        M = "VP8X".getBytes(Charset.defaultCharset());
        N = "VP8L".getBytes(Charset.defaultCharset());
        O = "VP8 ".getBytes(Charset.defaultCharset());
        P = "ANIM".getBytes(Charset.defaultCharset());
        Q = "ANMF".getBytes(Charset.defaultCharset());
        i = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        j = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        k = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        lrr[] lrrVarArr = {new lrr("NewSubfileType", 254, 4), new lrr("SubfileType", 255, 4), new lrr("ImageWidth", 256, 3, 4), new lrr("ImageLength", 257, 3, 4), new lrr("BitsPerSample", 258, 3), new lrr("Compression", 259, 3), new lrr("PhotometricInterpretation", 262, 3), new lrr("ImageDescription", 270, 2), new lrr("Make", 271, 2), new lrr("Model", 272, 2), new lrr("StripOffsets", 273, 3, 4), new lrr("Orientation", 274, 3), new lrr("SamplesPerPixel", 277, 3), new lrr("RowsPerStrip", 278, 3, 4), new lrr("StripByteCounts", 279, 3, 4), new lrr("XResolution", 282, 5), new lrr("YResolution", 283, 5), new lrr("PlanarConfiguration", 284, 3), new lrr("ResolutionUnit", 296, 3), new lrr("TransferFunction", 301, 3), new lrr("Software", 305, 2), new lrr("DateTime", 306, 2), new lrr("Artist", 315, 2), new lrr("WhitePoint", 318, 5), new lrr("PrimaryChromaticities", 319, 5), new lrr("SubIFDPointer", 330, 4), new lrr("JPEGInterchangeFormat", 513, 4), new lrr("JPEGInterchangeFormatLength", 514, 4), new lrr("YCbCrCoefficients", 529, 5), new lrr("YCbCrSubSampling", 530, 3), new lrr("YCbCrPositioning", 531, 3), new lrr("ReferenceBlackWhite", 532, 5), new lrr("Copyright", 33432, 2), new lrr("ExifIFDPointer", 34665, 4), new lrr("GPSInfoIFDPointer", 34853, 4), new lrr("SensorTopBorder", 4, 4), new lrr("SensorLeftBorder", 5, 4), new lrr("SensorBottomBorder", 6, 4), new lrr("SensorRightBorder", 7, 4), new lrr("ISO", 23, 3), new lrr("JpgFromRaw", 46, 7), new lrr("Xmp", 700, 1)};
        R = lrrVarArr;
        lrr[] lrrVarArr2 = {new lrr("ExposureTime", 33434, 5), new lrr("FNumber", 33437, 5), new lrr("ExposureProgram", 34850, 3), new lrr("SpectralSensitivity", 34852, 2), new lrr("PhotographicSensitivity", 34855, 3), new lrr("OECF", 34856, 7), new lrr("SensitivityType", 34864, 3), new lrr("StandardOutputSensitivity", 34865, 4), new lrr("RecommendedExposureIndex", 34866, 4), new lrr("ISOSpeed", 34867, 4), new lrr("ISOSpeedLatitudeyyy", 34868, 4), new lrr("ISOSpeedLatitudezzz", 34869, 4), new lrr("ExifVersion", 36864, 2), new lrr("DateTimeOriginal", 36867, 2), new lrr("DateTimeDigitized", 36868, 2), new lrr("OffsetTime", 36880, 2), new lrr("OffsetTimeOriginal", 36881, 2), new lrr("OffsetTimeDigitized", 36882, 2), new lrr("ComponentsConfiguration", 37121, 7), new lrr("CompressedBitsPerPixel", 37122, 5), new lrr("ShutterSpeedValue", 37377, 10), new lrr("ApertureValue", 37378, 5), new lrr("BrightnessValue", 37379, 10), new lrr("ExposureBiasValue", 37380, 10), new lrr("MaxApertureValue", 37381, 5), new lrr("SubjectDistance", 37382, 5), new lrr("MeteringMode", 37383, 3), new lrr("LightSource", 37384, 3), new lrr("Flash", 37385, 3), new lrr("FocalLength", 37386, 5), new lrr("SubjectArea", 37396, 3), new lrr("MakerNote", 37500, 7), new lrr("UserComment", 37510, 7), new lrr("SubSecTime", 37520, 2), new lrr("SubSecTimeOriginal", 37521, 2), new lrr("SubSecTimeDigitized", 37522, 2), new lrr("FlashpixVersion", 40960, 7), new lrr("ColorSpace", 40961, 3), new lrr("PixelXDimension", 40962, 3, 4), new lrr("PixelYDimension", 40963, 3, 4), new lrr("RelatedSoundFile", 40964, 2), new lrr("InteroperabilityIFDPointer", 40965, 4), new lrr("FlashEnergy", 41483, 5), new lrr("SpatialFrequencyResponse", 41484, 7), new lrr("FocalPlaneXResolution", 41486, 5), new lrr("FocalPlaneYResolution", 41487, 5), new lrr("FocalPlaneResolutionUnit", 41488, 3), new lrr("SubjectLocation", 41492, 3), new lrr("ExposureIndex", 41493, 5), new lrr("SensingMethod", 41495, 3), new lrr("FileSource", 41728, 7), new lrr("SceneType", 41729, 7), new lrr("CFAPattern", 41730, 7), new lrr("CustomRendered", 41985, 3), new lrr("ExposureMode", 41986, 3), new lrr("WhiteBalance", 41987, 3), new lrr("DigitalZoomRatio", 41988, 5), new lrr("FocalLengthIn35mmFilm", 41989, 3), new lrr("SceneCaptureType", 41990, 3), new lrr("GainControl", 41991, 3), new lrr("Contrast", 41992, 3), new lrr("Saturation", 41993, 3), new lrr("Sharpness", 41994, 3), new lrr("DeviceSettingDescription", 41995, 7), new lrr("SubjectDistanceRange", 41996, 3), new lrr("ImageUniqueID", 42016, 2), new lrr("CameraOwnerName", 42032, 2), new lrr("BodySerialNumber", 42033, 2), new lrr("LensSpecification", 42034, 5), new lrr("LensMake", 42035, 2), new lrr("LensModel", 42036, 2), new lrr("Gamma", 42240, 5), new lrr("DNGVersion", 50706, 1), new lrr("DefaultCropSize", 50720, 3, 4)};
        S = lrrVarArr2;
        lrr[] lrrVarArr3 = {new lrr("GPSVersionID", 0, 1), new lrr("GPSLatitudeRef", 1, 2), new lrr("GPSLatitude", 2, 5, 10), new lrr("GPSLongitudeRef", 3, 2), new lrr("GPSLongitude", 4, 5, 10), new lrr("GPSAltitudeRef", 5, 1), new lrr("GPSAltitude", 6, 5), new lrr("GPSTimeStamp", 7, 5), new lrr("GPSSatellites", 8, 2), new lrr("GPSStatus", 9, 2), new lrr("GPSMeasureMode", 10, 2), new lrr("GPSDOP", 11, 5), new lrr("GPSSpeedRef", 12, 2), new lrr("GPSSpeed", 13, 5), new lrr("GPSTrackRef", 14, 2), new lrr("GPSTrack", 15, 5), new lrr("GPSImgDirectionRef", 16, 2), new lrr("GPSImgDirection", 17, 5), new lrr("GPSMapDatum", 18, 2), new lrr("GPSDestLatitudeRef", 19, 2), new lrr("GPSDestLatitude", 20, 5), new lrr("GPSDestLongitudeRef", 21, 2), new lrr("GPSDestLongitude", 22, 5), new lrr("GPSDestBearingRef", 23, 2), new lrr("GPSDestBearing", 24, 5), new lrr("GPSDestDistanceRef", 25, 2), new lrr("GPSDestDistance", 26, 5), new lrr("GPSProcessingMethod", 27, 7), new lrr("GPSAreaInformation", 28, 7), new lrr("GPSDateStamp", 29, 2), new lrr("GPSDifferential", 30, 3), new lrr("GPSHPositioningError", 31, 5)};
        T = lrrVarArr3;
        lrr[] lrrVarArr4 = {new lrr("InteroperabilityIndex", 1, 2)};
        U = lrrVarArr4;
        lrr[] lrrVarArr5 = {new lrr("NewSubfileType", 254, 4), new lrr("SubfileType", 255, 4), new lrr("ThumbnailImageWidth", 256, 3, 4), new lrr("ThumbnailImageLength", 257, 3, 4), new lrr("BitsPerSample", 258, 3), new lrr("Compression", 259, 3), new lrr("PhotometricInterpretation", 262, 3), new lrr("ImageDescription", 270, 2), new lrr("Make", 271, 2), new lrr("Model", 272, 2), new lrr("StripOffsets", 273, 3, 4), new lrr("ThumbnailOrientation", 274, 3), new lrr("SamplesPerPixel", 277, 3), new lrr("RowsPerStrip", 278, 3, 4), new lrr("StripByteCounts", 279, 3, 4), new lrr("XResolution", 282, 5), new lrr("YResolution", 283, 5), new lrr("PlanarConfiguration", 284, 3), new lrr("ResolutionUnit", 296, 3), new lrr("TransferFunction", 301, 3), new lrr("Software", 305, 2), new lrr("DateTime", 306, 2), new lrr("Artist", 315, 2), new lrr("WhitePoint", 318, 5), new lrr("PrimaryChromaticities", 319, 5), new lrr("SubIFDPointer", 330, 4), new lrr("JPEGInterchangeFormat", 513, 4), new lrr("JPEGInterchangeFormatLength", 514, 4), new lrr("YCbCrCoefficients", 529, 5), new lrr("YCbCrSubSampling", 530, 3), new lrr("YCbCrPositioning", 531, 3), new lrr("ReferenceBlackWhite", 532, 5), new lrr("Copyright", 33432, 2), new lrr("ExifIFDPointer", 34665, 4), new lrr("GPSInfoIFDPointer", 34853, 4), new lrr("DNGVersion", 50706, 1), new lrr("DefaultCropSize", 50720, 3, 4)};
        V = lrrVarArr5;
        W = new lrr("StripOffsets", 273, 3);
        lrr[] lrrVarArr6 = {new lrr("ThumbnailImage", 256, 7), new lrr("CameraSettingsIFDPointer", 8224, 4), new lrr("ImageProcessingIFDPointer", 8256, 4)};
        X = lrrVarArr6;
        lrr[] lrrVarArr7 = {new lrr("PreviewImageStart", 257, 4), new lrr("PreviewImageLength", 258, 4)};
        Y = lrrVarArr7;
        lrr[] lrrVarArr8 = {new lrr("AspectFrame", 4371, 3)};
        Z = lrrVarArr8;
        lrr[] lrrVarArr9 = {new lrr("ColorSpace", 55, 3)};
        aa = lrrVarArr9;
        l = new lrr[][]{lrrVarArr, lrrVarArr2, lrrVarArr3, lrrVarArr4, lrrVarArr5, lrrVarArr, lrrVarArr6, lrrVarArr7, lrrVarArr8, lrrVarArr9};
        ab = new lrr[]{new lrr("SubIFDPointer", 330, 4), new lrr("ExifIFDPointer", 34665, 4), new lrr("GPSInfoIFDPointer", 34853, 4), new lrr("InteroperabilityIFDPointer", 40965, 4), new lrr("CameraSettingsIFDPointer", 8224, 1), new lrr("ImageProcessingIFDPointer", 8256, 1)};
        ac = new HashMap[10];
        ad = new HashMap[10];
        ae = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        af = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        m = charsetForName;
        n = "Exif\u0000\u0000".getBytes(charsetForName);
        o = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        g = simpleDateFormat;
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        h = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i2 = 0;
        while (true) {
            lrr[][] lrrVarArr10 = l;
            int length = lrrVarArr10.length;
            if (i2 >= 10) {
                lrr[] lrrVarArr11 = ab;
                Integer numValueOf = Integer.valueOf(lrrVarArr11[0].a);
                HashMap map = af;
                map.put(numValueOf, 5);
                map.put(Integer.valueOf(lrrVarArr11[1].a), 1);
                map.put(Integer.valueOf(lrrVarArr11[2].a), 2);
                map.put(Integer.valueOf(lrrVarArr11[3].a), 3);
                map.put(Integer.valueOf(lrrVarArr11[4].a), 7);
                map.put(Integer.valueOf(lrrVarArr11[5].a), 8);
                p = Pattern.compile(".*[1-9].*");
                ag = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                ah = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                ai = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            ac[i2] = new HashMap();
            ad[i2] = new HashMap();
            for (lrr lrrVar : lrrVarArr10[i2]) {
                ac[i2].put(Integer.valueOf(lrrVar.a), lrrVar);
                ad[i2].put(lrrVar.b, lrrVar);
            }
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lru(InputStream inputStream) throws IOException {
        int length = l.length;
        this.ak = new HashMap[10];
        this.al = new HashSet(10);
        this.am = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        FileDescriptor fd = null;
        this.q = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.aj = (AssetManager.AssetInputStream) inputStream;
            this.r = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            if (G(fileInputStream.getFD())) {
                this.aj = null;
                fd = fileInputStream.getFD();
            } else {
                this.aj = null;
            }
            this.r = fd;
        }
        u(inputStream);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A(int i2, String str, String str2) {
        HashMap[] mapArr = this.ak;
        if (mapArr[i2].isEmpty() || mapArr[i2].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i2];
        map.put(str2, (lrq) map.get(str));
        mapArr[i2].remove(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void B(lro lroVar) throws Throwable {
        lrq lrqVar;
        int iB;
        HashMap map = this.ak[4];
        lrq lrqVar2 = (lrq) map.get("Compression");
        if (lrqVar2 == null) {
            this.x = 6;
            s(lroVar, map);
            return;
        }
        int iB2 = lrqVar2.b(this.am);
        this.x = iB2;
        if (iB2 != 1) {
            if (iB2 == 6) {
                s(lroVar, map);
                return;
            } else if (iB2 != 7) {
                return;
            }
        }
        lrq lrqVar3 = (lrq) map.get("BitsPerSample");
        if (lrqVar3 != null) {
            int[] iArr = (int[]) lrqVar3.l(this.am);
            int[] iArr2 = b;
            if (Arrays.equals(iArr2, iArr) || (this.s == 3 && (lrqVar = (lrq) map.get("PhotometricInterpretation")) != null && ((iB = lrqVar.b(this.am)) != 1 ? !(iB != 6 || !Arrays.equals(iArr, iArr2)) : Arrays.equals(iArr, c)))) {
                t(lroVar, map);
                return;
            }
        }
        if (a) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void C(int i2, int i3) throws Throwable {
        HashMap[] mapArr = this.ak;
        if (mapArr[i2].isEmpty() || mapArr[i3].isEmpty()) {
            if (a) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        lrq lrqVar = (lrq) mapArr[i2].get("ImageLength");
        lrq lrqVar2 = (lrq) mapArr[i2].get("ImageWidth");
        lrq lrqVar3 = (lrq) mapArr[i3].get("ImageLength");
        lrq lrqVar4 = (lrq) mapArr[i3].get("ImageWidth");
        if (lrqVar == null || lrqVar2 == null) {
            if (a) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (lrqVar3 == null || lrqVar4 == null) {
            if (a) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iB = lrqVar.b(this.am);
        int iB2 = lrqVar2.b(this.am);
        int iB3 = lrqVar3.b(this.am);
        int iB4 = lrqVar4.b(this.am);
        if (iB >= iB3 || iB2 >= iB4) {
            return;
        }
        HashMap map = mapArr[i2];
        mapArr[i2] = mapArr[i3];
        mapArr[i3] = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void D(CRC32 crc32, int i2) {
        crc32.update(i2 >>> 24);
        crc32.update(i2 >>> 16);
        crc32.update(i2 >>> 8);
        crc32.update(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void E(lrt lrtVar, int i2) throws Throwable {
        lrq lrqVarJ;
        lrq lrqVarJ2;
        HashMap[] mapArr = this.ak;
        lrq lrqVar = (lrq) mapArr[i2].get("DefaultCropSize");
        lrq lrqVar2 = (lrq) mapArr[i2].get("SensorTopBorder");
        lrq lrqVar3 = (lrq) mapArr[i2].get("SensorLeftBorder");
        lrq lrqVar4 = (lrq) mapArr[i2].get("SensorBottomBorder");
        lrq lrqVar5 = (lrq) mapArr[i2].get("SensorRightBorder");
        if (lrqVar != null) {
            if (lrqVar.a == 5) {
                lrs[] lrsVarArr = (lrs[]) lrqVar.l(this.am);
                if (lrsVarArr == null || lrsVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=".concat(String.valueOf(Arrays.toString(lrsVarArr))));
                    return;
                } else {
                    lrqVarJ = lrq.h(lrsVarArr[0], this.am);
                    lrqVarJ2 = lrq.h(lrsVarArr[1], this.am);
                }
            } else {
                int[] iArr = (int[]) lrqVar.l(this.am);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=".concat(String.valueOf(Arrays.toString(iArr))));
                    return;
                } else {
                    lrqVarJ = lrq.j(iArr[0], this.am);
                    lrqVarJ2 = lrq.j(iArr[1], this.am);
                }
            }
            mapArr[i2].put("ImageWidth", lrqVarJ);
            mapArr[i2].put("ImageLength", lrqVarJ2);
            return;
        }
        if (lrqVar2 != null && lrqVar3 != null && lrqVar4 != null && lrqVar5 != null) {
            int iB = lrqVar2.b(this.am);
            int iB2 = lrqVar4.b(this.am);
            int iB3 = lrqVar5.b(this.am);
            int iB4 = lrqVar3.b(this.am);
            if (iB2 <= iB || iB3 <= iB4) {
                return;
            }
            lrq lrqVarJ3 = lrq.j(iB2 - iB, this.am);
            lrq lrqVarJ4 = lrq.j(iB3 - iB4, this.am);
            mapArr[i2].put("ImageLength", lrqVarJ3);
            mapArr[i2].put("ImageWidth", lrqVarJ4);
            return;
        }
        lrq lrqVar6 = (lrq) mapArr[i2].get("ImageLength");
        lrq lrqVar7 = (lrq) mapArr[i2].get("ImageWidth");
        if (lrqVar6 == null || lrqVar7 == null) {
            lrq lrqVar8 = (lrq) mapArr[i2].get("JPEGInterchangeFormat");
            lrq lrqVar9 = (lrq) mapArr[i2].get("JPEGInterchangeFormatLength");
            if (lrqVar8 == null || lrqVar9 == null) {
                return;
            }
            int iB5 = lrqVar8.b(this.am);
            int iB6 = lrqVar8.b(this.am);
            lrtVar.c(iB5);
            byte[] bArr = new byte[iB6];
            lrtVar.readFully(bArr);
            o(new lro(bArr), iB5, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void F() throws Throwable {
        C(0, 5);
        C(0, 4);
        C(5, 4);
        HashMap[] mapArr = this.ak;
        lrq lrqVar = (lrq) mapArr[1].get("PixelXDimension");
        lrq lrqVar2 = (lrq) mapArr[1].get("PixelYDimension");
        if (lrqVar != null && lrqVar2 != null) {
            mapArr[0].put("ImageWidth", lrqVar);
            mapArr[0].put("ImageLength", lrqVar2);
        }
        if (mapArr[4].isEmpty() && H(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!H(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        A(0, "ThumbnailOrientation", "Orientation");
        A(0, "ThumbnailImageLength", "ImageLength");
        A(0, "ThumbnailImageWidth", "ImageWidth");
        A(5, "ThumbnailOrientation", "Orientation");
        A(5, "ThumbnailImageLength", "ImageLength");
        A(5, "ThumbnailImageWidth", "ImageWidth");
        A(4, "Orientation", "ThumbnailOrientation");
        A(4, "ImageLength", "ThumbnailImageLength");
        A(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean G(FileDescriptor fileDescriptor) throws ErrnoException {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!a) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean H(HashMap map) {
        lrq lrqVar = (lrq) map.get("ImageLength");
        lrq lrqVar2 = (lrq) map.get("ImageWidth");
        if (lrqVar == null || lrqVar2 == null) {
            return false;
        }
        return lrqVar.b(this.am) <= 512 && lrqVar2.b(this.am) <= 512;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void I(lro lroVar, lrp lrpVar, byte[] bArr) throws IOException {
        int i2 = lroVar.readInt();
        lrpVar.write(bArr);
        lrpVar.b(i2);
        if (i2 % 2 == 1) {
            i2++;
        }
        lrv.c(lroVar, lrpVar, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int J(byte[] bArr) throws Throwable {
        lro lroVar;
        long j2;
        byte[] bArr2;
        long j3;
        lro lroVar2 = null;
        try {
            try {
                lroVar = new lro(bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            j2 = lroVar.readInt();
            bArr2 = new byte[4];
            lroVar.readFully(bArr2);
        } catch (Exception e3) {
            e = e3;
            lroVar2 = lroVar;
            if (a) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (lroVar2 != null) {
                lroVar2.close();
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
            lroVar2 = lroVar;
            if (lroVar2 != null) {
                lroVar2.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, B)) {
            lroVar.close();
            return 0;
        }
        if (j2 == 1) {
            j2 = lroVar.readLong();
            j3 = 16;
            if (j2 < 16) {
                lroVar.close();
                return 0;
            }
        } else {
            j3 = 8;
        }
        if (j2 > 5000) {
            j2 = 5000;
        }
        long j4 = j2 - j3;
        if (j4 < 8) {
            lroVar.close();
            return 0;
        }
        byte[] bArr3 = new byte[4];
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (long j5 = 0; j5 < (j4 >> 2); j5++) {
            try {
                lroVar.readFully(bArr3);
                if (j5 != 1) {
                    if (Arrays.equals(bArr3, C)) {
                        z = true;
                    } else if (Arrays.equals(bArr3, D)) {
                        z2 = true;
                    } else if (Arrays.equals(bArr3, E) || Arrays.equals(bArr3, F)) {
                        z3 = true;
                    }
                    if (!z) {
                        continue;
                    } else {
                        if (z2) {
                            lroVar.close();
                            return 12;
                        }
                        if (z3) {
                            lroVar.close();
                            return 15;
                        }
                    }
                }
            } catch (EOFException unused) {
                lroVar.close();
                return 0;
            }
        }
        lroVar.close();
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ByteOrder K(lro lroVar) throws IOException {
        short s = lroVar.readShort();
        if (s == 18761) {
            if (a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s != 19789) {
            throw new IOException("Invalid byte order: ".concat(String.valueOf(Integer.toHexString(s))));
        }
        if (a) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void L(lro lroVar, lrp lrpVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            lroVar.readFully(bArr3);
            I(lroVar, lrpVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static double a(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d3 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d4 = d2 + (d3 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals(VCardConstants.PROPERTY_N) && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d4;
            }
            return -d4;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int k(int i2) {
        if (i2 != 4) {
            return (i2 == 9 || i2 == 15 || i2 == 12 || i2 == 13) ? 2 : 1;
        }
        return 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Pair l(String str) throws NumberFormatException {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairL = l(strArrSplit[0]);
            if (((Integer) pairL.first).intValue() != 2) {
                for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                    Pair pairL2 = l(strArrSplit[i2]);
                    int iIntValue = (((Integer) pairL2.first).equals(pairL.first) || ((Integer) pairL2.second).equals(pairL.first)) ? ((Integer) pairL.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairL.second).intValue() == -1 || !(((Integer) pairL2.first).equals(pairL.second) || ((Integer) pairL2.second).equals(pairL.second))) ? -1 : ((Integer) pairL.second).intValue();
                    if (iIntValue == -1) {
                        if (iIntValue2 == -1) {
                            return new Pair(2, -1);
                        }
                        iIntValue = -1;
                    }
                    if (iIntValue == -1) {
                        pairL = new Pair(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairL = new Pair(Integer.valueOf(iIntValue), -1);
                    }
                }
            }
            return pairL;
        }
        if (str.contains("/")) {
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j2 >= 0 && j3 >= 0) {
                        if (j2 <= 2147483647L && j3 <= 2147483647L) {
                            return new Pair(10, 5);
                        }
                        return new Pair(5, -1);
                    }
                    return new Pair(10, -1);
                } catch (NumberFormatException unused) {
                }
            }
            return new Pair(2, -1);
        }
        try {
            try {
                long j4 = Long.parseLong(str);
                Long lValueOf = Long.valueOf(j4);
                lValueOf.getClass();
                if (j4 >= 0) {
                    lValueOf.getClass();
                    if (j4 <= 65535) {
                        return new Pair(3, 4);
                    }
                }
                lValueOf.getClass();
                return j4 < 0 ? new Pair(9, -1) : new Pair(4, -1);
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        } catch (NumberFormatException unused3) {
            Double.parseDouble(str);
            return new Pair(12, -1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final lrq m(String str) {
        lrq lrqVar;
        lrq lrqVar2;
        if ("ISOSpeedRatings".equals(str)) {
            if (a) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        int i2 = 0;
        if ("Xmp".equals(str) && k(this.s) == 2 && (lrqVar2 = this.z) != null) {
            return lrqVar2;
        }
        while (true) {
            int length = l.length;
            if (i2 >= 10) {
                if (!"Xmp".equals(str) || (lrqVar = this.z) == null) {
                    return null;
                }
                return lrqVar;
            }
            lrq lrqVar3 = (lrq) this.ak[i2].get(str);
            if (lrqVar3 != null) {
                return lrqVar3;
            }
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n() {
        String strE = e("DateTimeOriginal");
        if (strE != null && e("DateTime") == null) {
            this.ak[0].put("DateTime", lrq.e(strE));
        }
        if (e("ImageWidth") == null) {
            this.ak[0].put("ImageWidth", lrq.f(0L, this.am));
        }
        if (e("ImageLength") == null) {
            this.ak[0].put("ImageLength", lrq.f(0L, this.am));
        }
        if (e("Orientation") == null) {
            this.ak[0].put("Orientation", lrq.f(0L, this.am));
        }
        if (e("LightSource") == null) {
            this.ak[1].put("LightSource", lrq.f(0L, this.am));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015a, code lost:
    
        r23.c = r22.am;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015e, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0096. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0099. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x009c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0147 A[LOOP:0: B:10:0x0032->B:55:0x0147, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void o(lro lroVar, int i2, int i3) throws Throwable {
        boolean z = a;
        if (z) {
            Objects.toString(lroVar);
            Log.d("ExifInterface", "getJpegAttributes starting with: ".concat(lroVar.toString()));
        }
        lroVar.c = ByteOrder.BIG_ENDIAN;
        byte b2 = lroVar.readByte();
        byte b3 = -1;
        if (b2 != -1) {
            throw new IOException("Invalid marker: ".concat(String.valueOf(Integer.toHexString(b2 & 255))));
        }
        if (lroVar.readByte() != -40) {
            throw new IOException("Invalid marker: ".concat(String.valueOf(Integer.toHexString(255))));
        }
        int i4 = 2;
        while (true) {
            byte b4 = lroVar.readByte();
            if (b4 != b3) {
                throw new IOException("Invalid marker:".concat(String.valueOf(Integer.toHexString(b4 & 255))));
            }
            byte b5 = lroVar.readByte();
            if (z) {
                Log.d("ExifInterface", "Found JPEG segment indicator: ".concat(String.valueOf(Integer.toHexString(b5 & 255))));
            }
            if (b5 != -39 && b5 != -38) {
                int unsignedShort = lroVar.readUnsignedShort();
                int i5 = unsignedShort - 2;
                int i6 = i4 + 4;
                if (z) {
                    Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(b5 & 255) + " (length: " + unsignedShort + ")");
                }
                if (i5 < 0) {
                    throw new IOException("Invalid length");
                }
                if (b5 == -31) {
                    byte[] bArr = new byte[i5];
                    lroVar.readFully(bArr);
                    int i7 = i6 + i5;
                    byte[] bArr2 = n;
                    if (lrv.d(bArr, bArr2)) {
                        int length = bArr2.length;
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length, i5);
                        this.y = i2 + i6 + length;
                        x(bArrCopyOfRange, i3);
                        B(new lro(bArrCopyOfRange));
                    } else {
                        byte[] bArr3 = o;
                        if (lrv.d(bArr, bArr3)) {
                            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr3.length, i5);
                            this.z = new lrq(1, bArrCopyOfRange2.length, i6 + r11, bArrCopyOfRange2);
                            this.A = true;
                        }
                    }
                    i6 = i7;
                } else if (b5 != -2) {
                    switch (b5) {
                        default:
                            switch (b5) {
                                default:
                                    switch (b5) {
                                        default:
                                            switch (b5) {
                                            }
                                        case -55:
                                        case -54:
                                        case -53:
                                            lroVar.b(1);
                                            HashMap[] mapArr = this.ak;
                                            mapArr[i3].put(i3 != 4 ? "ImageLength" : "ThumbnailImageLength", lrq.f(lroVar.readUnsignedShort(), this.am));
                                            mapArr[i3].put(i3 != 4 ? "ImageWidth" : "ThumbnailImageWidth", lrq.f(lroVar.readUnsignedShort(), this.am));
                                            i5 = unsignedShort - 7;
                                            break;
                                    }
                                case -59:
                                case -58:
                                case -57:
                                    break;
                            }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            break;
                    }
                    if (i5 >= 0) {
                        throw new IOException("Invalid length");
                    }
                    lroVar.b(i5);
                    i4 = i6 + i5;
                    b3 = -1;
                } else {
                    byte[] bArr4 = new byte[i5];
                    lroVar.readFully(bArr4);
                    if (e("UserComment") == null) {
                        this.ak[1].put("UserComment", lrq.e(new String(bArr4, m)));
                    }
                }
                i5 = 0;
                if (i5 >= 0) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        r17.A = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void p(lro lroVar) throws Throwable {
        byte[] bArr;
        int length;
        if (a) {
            Objects.toString(lroVar);
            Log.d("ExifInterface", "getPngAttributes starting with: ".concat(lroVar.toString()));
        }
        lroVar.c = ByteOrder.BIG_ENDIAN;
        int i2 = lroVar.b;
        int length2 = e.length;
        lroVar.b(8);
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (z && z2) {
                break;
            }
            try {
                int i3 = lroVar.readInt();
                int i4 = lroVar.readInt();
                int i5 = lroVar.b;
                int i6 = i5 + i3;
                int i7 = i5 - i2;
                if (i7 == 16) {
                    if (i4 != 1229472850) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                    }
                    i7 = 16;
                }
                if (i4 == 1229278788) {
                    break;
                }
                if (i4 == 1700284774) {
                    if (z) {
                        continue;
                    } else {
                        this.y = i7;
                        byte[] bArr2 = new byte[i3];
                        lroVar.readFully(bArr2);
                        int i8 = lroVar.readInt();
                        CRC32 crc32 = new CRC32();
                        D(crc32, 1700284774);
                        crc32.update(bArr2);
                        if (((int) crc32.getValue()) != i8) {
                            throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i8 + ", calculated CRC value: " + crc32.getValue());
                        }
                        x(bArr2, 0);
                        F();
                        B(new lro(bArr2));
                        z = true;
                    }
                } else if (i4 == 1767135348 && !z2 && i3 >= (length = (bArr = f).length)) {
                    byte[] bArr3 = new byte[length];
                    lroVar.readFully(bArr3);
                    if (Arrays.equals(bArr3, bArr)) {
                        int i9 = lroVar.b - i2;
                        int i10 = i3 - length;
                        byte[] bArr4 = new byte[i10];
                        lroVar.readFully(bArr4);
                        this.z = new lrq(1, i10, i9, bArr4);
                        z2 = true;
                    }
                }
                lroVar.b((i6 + 4) - lroVar.b);
            } catch (EOFException e2) {
                throw new IOException("Encountered corrupt PNG file.", e2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(lrt lrtVar) throws Throwable {
        v(lrtVar);
        y(lrtVar, 0);
        E(lrtVar, 0);
        E(lrtVar, 5);
        E(lrtVar, 4);
        F();
        if (this.s == 8) {
            HashMap[] mapArr = this.ak;
            lrq lrqVar = (lrq) mapArr[1].get("MakerNote");
            if (lrqVar != null) {
                lrt lrtVar2 = new lrt(lrqVar.d);
                lrtVar2.c = this.am;
                lrtVar2.b(6);
                y(lrtVar2, 9);
                lrq lrqVar2 = (lrq) mapArr[9].get("ColorSpace");
                if (lrqVar2 != null) {
                    mapArr[1].put("ColorSpace", lrqVar2);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(lro lroVar) throws Throwable {
        if (a) {
            Objects.toString(lroVar);
            Log.d("ExifInterface", "getWebpAttributes starting with: ".concat(lroVar.toString()));
        }
        lroVar.c = ByteOrder.LITTLE_ENDIAN;
        int length = I.length;
        lroVar.b(4);
        int i2 = lroVar.readInt() + 8;
        int length2 = J.length;
        lroVar.b(4);
        int i3 = 12;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                lroVar.readFully(bArr);
                int i4 = lroVar.readInt();
                int i5 = i3 + 8;
                if (Arrays.equals(K, bArr)) {
                    byte[] bArrCopyOfRange = new byte[i4];
                    lroVar.readFully(bArrCopyOfRange);
                    byte[] bArr2 = n;
                    if (lrv.d(bArrCopyOfRange, bArr2)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr2.length, i4);
                    }
                    this.y = i5;
                    x(bArrCopyOfRange, 0);
                    B(new lro(bArrCopyOfRange));
                    return;
                }
                if (i4 % 2 == 1) {
                    i4++;
                }
                i3 = i5 + i4;
                if (i3 == i2) {
                    return;
                }
                if (i3 > i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                lroVar.b(i4);
            } catch (EOFException e2) {
                throw new IOException("Encountered corrupt WebP file.", e2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(lro lroVar, HashMap map) throws Throwable {
        lrq lrqVar = (lrq) map.get("JPEGInterchangeFormat");
        lrq lrqVar2 = (lrq) map.get("JPEGInterchangeFormatLength");
        if (lrqVar == null || lrqVar2 == null) {
            return;
        }
        int iB = lrqVar.b(this.am);
        int iB2 = lrqVar2.b(this.am);
        if (this.s == 7) {
            iB += this.ap;
        }
        if (iB > 0 && iB2 > 0) {
            this.t = true;
            if (this.q == null && this.aj == null && this.r == null) {
                byte[] bArr = new byte[iB2];
                lroVar.b(iB);
                lroVar.readFully(bArr);
                this.w = bArr;
            }
            this.an = iB;
            this.ao = iB2;
        }
        if (a) {
            Log.d("ExifInterface", a.s(iB2, iB, "Setting thumbnail attributes with offset: ", ", length: "));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(lro lroVar, HashMap map) throws IOException {
        int length;
        int length2;
        int i2;
        lrq lrqVar = (lrq) map.get("StripOffsets");
        lrq lrqVar2 = (lrq) map.get("StripByteCounts");
        if (lrqVar == null || lrqVar2 == null) {
            return;
        }
        long[] jArrE = lrv.e(lrqVar.l(this.am));
        long[] jArrE2 = lrv.e(lrqVar2.l(this.am));
        if (jArrE == null || (length = jArrE.length) == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrE2 == null || (length2 = jArrE2.length) == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (length != length2) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j2 = 0;
        for (long j3 : jArrE2) {
            j2 += j3;
        }
        int i3 = (int) j2;
        byte[] bArr = new byte[i3];
        this.v = true;
        this.u = true;
        this.t = true;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int length3 = jArrE.length;
            if (i4 >= length3) {
                int i7 = i3;
                this.w = bArr;
                if (this.v) {
                    this.an = (int) jArrE[0];
                    this.ao = i7;
                    return;
                }
                return;
            }
            int i8 = (int) jArrE[i4];
            int i9 = (int) jArrE2[i4];
            if (i4 < length3 - 1) {
                i2 = i3;
                if (i8 + i9 != jArrE[i4 + 1]) {
                    this.v = false;
                }
            } else {
                i2 = i3;
            }
            int i10 = i8 - i5;
            if (i10 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                lroVar.b(i10);
                int i11 = i5 + i10;
                byte[] bArr2 = new byte[i9];
                try {
                    lroVar.readFully(bArr2);
                    i4++;
                    i5 = i11 + i9;
                    System.arraycopy(bArr2, 0, bArr, i6, i9);
                    i6 += i9;
                    i3 = i2;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", a.e(i9, "Failed to read ", " bytes."));
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", a.e(i10, "Failed to skip ", " bytes."));
                return;
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:241:0x0286 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e6 A[Catch: all -> 0x03d6, RuntimeException -> 0x03d8, TryCatch #1 {RuntimeException -> 0x03d8, blocks: (B:141:0x028b, B:143:0x02b1, B:150:0x02e6, B:152:0x02f9, B:154:0x030c, B:163:0x0323, B:166:0x0336, B:168:0x0340, B:170:0x0354, B:171:0x0361, B:172:0x0368, B:173:0x0369, B:174:0x0370, B:175:0x0371, B:178:0x0381, B:179:0x03a0, B:181:0x03a4, B:145:0x02c5, B:147:0x02cb), top: B:238:0x028b, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f9 A[Catch: all -> 0x03d6, RuntimeException -> 0x03d8, TryCatch #1 {RuntimeException -> 0x03d8, blocks: (B:141:0x028b, B:143:0x02b1, B:150:0x02e6, B:152:0x02f9, B:154:0x030c, B:163:0x0323, B:166:0x0336, B:168:0x0340, B:170:0x0354, B:171:0x0361, B:172:0x0368, B:173:0x0369, B:174:0x0370, B:175:0x0371, B:178:0x0381, B:179:0x03a0, B:181:0x03a4, B:145:0x02c5, B:147:0x02cb), top: B:238:0x028b, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030c A[Catch: all -> 0x03d6, RuntimeException -> 0x03d8, TryCatch #1 {RuntimeException -> 0x03d8, blocks: (B:141:0x028b, B:143:0x02b1, B:150:0x02e6, B:152:0x02f9, B:154:0x030c, B:163:0x0323, B:166:0x0336, B:168:0x0340, B:170:0x0354, B:171:0x0361, B:172:0x0368, B:173:0x0369, B:174:0x0370, B:175:0x0371, B:178:0x0381, B:179:0x03a0, B:181:0x03a4, B:145:0x02c5, B:147:0x02cb), top: B:238:0x028b, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0340 A[Catch: all -> 0x03d6, RuntimeException -> 0x03d8, TryCatch #1 {RuntimeException -> 0x03d8, blocks: (B:141:0x028b, B:143:0x02b1, B:150:0x02e6, B:152:0x02f9, B:154:0x030c, B:163:0x0323, B:166:0x0336, B:168:0x0340, B:170:0x0354, B:171:0x0361, B:172:0x0368, B:173:0x0369, B:174:0x0370, B:175:0x0371, B:178:0x0381, B:179:0x03a0, B:181:0x03a4, B:145:0x02c5, B:147:0x02cb), top: B:238:0x028b, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0369 A[Catch: all -> 0x03d6, RuntimeException -> 0x03d8, TryCatch #1 {RuntimeException -> 0x03d8, blocks: (B:141:0x028b, B:143:0x02b1, B:150:0x02e6, B:152:0x02f9, B:154:0x030c, B:163:0x0323, B:166:0x0336, B:168:0x0340, B:170:0x0354, B:171:0x0361, B:172:0x0368, B:173:0x0369, B:174:0x0370, B:175:0x0371, B:178:0x0381, B:179:0x03a0, B:181:0x03a4, B:145:0x02c5, B:147:0x02cb), top: B:238:0x028b, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03a4 A[Catch: all -> 0x03d6, RuntimeException -> 0x03d8, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x03d8, blocks: (B:141:0x028b, B:143:0x02b1, B:150:0x02e6, B:152:0x02f9, B:154:0x030c, B:163:0x0323, B:166:0x0336, B:168:0x0340, B:170:0x0354, B:171:0x0361, B:172:0x0368, B:173:0x0369, B:174:0x0370, B:175:0x0371, B:178:0x0381, B:179:0x03a0, B:181:0x03a4, B:145:0x02c5, B:147:0x02cb), top: B:238:0x028b, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03ed A[Catch: all -> 0x04c2, UnsupportedOperationException -> 0x04c4, IOException -> 0x04c6, TryCatch #0 {UnsupportedOperationException -> 0x04c4, blocks: (B:3:0x0009, B:5:0x0010, B:6:0x001c, B:7:0x0031, B:9:0x0045, B:11:0x004d, B:12:0x0059, B:14:0x005c, B:16:0x0064, B:27:0x0089, B:41:0x00b4, B:54:0x00d3, B:56:0x00d8, B:59:0x00e0, B:61:0x00e5, B:64:0x00ee, B:66:0x00f3, B:68:0x00f8, B:71:0x0102, B:73:0x0107, B:48:0x00c6, B:49:0x00c9, B:52:0x00ce, B:34:0x0098, B:35:0x009b, B:38:0x00a0, B:79:0x011f, B:86:0x0130, B:90:0x0142, B:92:0x0153, B:94:0x017e, B:98:0x018f, B:101:0x01aa, B:102:0x01b8, B:104:0x01c4, B:106:0x01ce, B:109:0x01d2, B:111:0x01d9, B:113:0x01df, B:115:0x01e7, B:116:0x01eb, B:117:0x0203, B:95:0x0184, B:97:0x018a, B:183:0x03cb, B:120:0x021a, B:121:0x021f, B:123:0x0223, B:124:0x0233, B:126:0x0244, B:127:0x0251, B:130:0x0267, B:131:0x026e, B:135:0x0279, B:138:0x027e, B:139:0x0285, B:140:0x0286, B:182:0x03c8, B:190:0x03e1, B:191:0x03e4, B:192:0x03e5, B:193:0x03ec, B:194:0x03ed, B:196:0x03f6, B:198:0x03fe, B:201:0x0407, B:202:0x040c, B:204:0x0410, B:205:0x0420, B:207:0x0470, B:210:0x047c, B:212:0x048a, B:214:0x04ae, B:215:0x04ba, B:75:0x010c, B:77:0x0114), top: B:237:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03f6 A[Catch: all -> 0x04c2, UnsupportedOperationException -> 0x04c4, IOException -> 0x04c6, TryCatch #0 {UnsupportedOperationException -> 0x04c4, blocks: (B:3:0x0009, B:5:0x0010, B:6:0x001c, B:7:0x0031, B:9:0x0045, B:11:0x004d, B:12:0x0059, B:14:0x005c, B:16:0x0064, B:27:0x0089, B:41:0x00b4, B:54:0x00d3, B:56:0x00d8, B:59:0x00e0, B:61:0x00e5, B:64:0x00ee, B:66:0x00f3, B:68:0x00f8, B:71:0x0102, B:73:0x0107, B:48:0x00c6, B:49:0x00c9, B:52:0x00ce, B:34:0x0098, B:35:0x009b, B:38:0x00a0, B:79:0x011f, B:86:0x0130, B:90:0x0142, B:92:0x0153, B:94:0x017e, B:98:0x018f, B:101:0x01aa, B:102:0x01b8, B:104:0x01c4, B:106:0x01ce, B:109:0x01d2, B:111:0x01d9, B:113:0x01df, B:115:0x01e7, B:116:0x01eb, B:117:0x0203, B:95:0x0184, B:97:0x018a, B:183:0x03cb, B:120:0x021a, B:121:0x021f, B:123:0x0223, B:124:0x0233, B:126:0x0244, B:127:0x0251, B:130:0x0267, B:131:0x026e, B:135:0x0279, B:138:0x027e, B:139:0x0285, B:140:0x0286, B:182:0x03c8, B:190:0x03e1, B:191:0x03e4, B:192:0x03e5, B:193:0x03ec, B:194:0x03ed, B:196:0x03f6, B:198:0x03fe, B:201:0x0407, B:202:0x040c, B:204:0x0410, B:205:0x0420, B:207:0x0470, B:210:0x047c, B:212:0x048a, B:214:0x04ae, B:215:0x04ba, B:75:0x010c, B:77:0x0114), top: B:237:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04cb A[Catch: all -> 0x04c2, TRY_LEAVE, TryCatch #2 {all -> 0x04c2, blocks: (B:3:0x0009, B:5:0x0010, B:6:0x001c, B:7:0x0031, B:9:0x0045, B:11:0x004d, B:12:0x0059, B:14:0x005c, B:16:0x0064, B:27:0x0089, B:41:0x00b4, B:54:0x00d3, B:56:0x00d8, B:59:0x00e0, B:61:0x00e5, B:64:0x00ee, B:66:0x00f3, B:68:0x00f8, B:71:0x0102, B:73:0x0107, B:48:0x00c6, B:49:0x00c9, B:52:0x00ce, B:34:0x0098, B:35:0x009b, B:38:0x00a0, B:79:0x011f, B:86:0x0130, B:90:0x0142, B:92:0x0153, B:94:0x017e, B:98:0x018f, B:101:0x01aa, B:102:0x01b8, B:104:0x01c4, B:106:0x01ce, B:109:0x01d2, B:111:0x01d9, B:113:0x01df, B:115:0x01e7, B:116:0x01eb, B:117:0x0203, B:95:0x0184, B:97:0x018a, B:183:0x03cb, B:120:0x021a, B:121:0x021f, B:123:0x0223, B:124:0x0233, B:126:0x0244, B:127:0x0251, B:130:0x0267, B:131:0x026e, B:135:0x0279, B:138:0x027e, B:139:0x0285, B:140:0x0286, B:182:0x03c8, B:190:0x03e1, B:191:0x03e4, B:192:0x03e5, B:193:0x03ec, B:194:0x03ed, B:196:0x03f6, B:198:0x03fe, B:201:0x0407, B:202:0x040c, B:204:0x0410, B:205:0x0420, B:207:0x0470, B:210:0x047c, B:212:0x048a, B:214:0x04ae, B:215:0x04ba, B:75:0x010c, B:77:0x0114, B:222:0x04c7, B:224:0x04cb), top: B:237:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04d7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x010a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8 A[Catch: all -> 0x04c2, UnsupportedOperationException -> 0x04c4, IOException -> 0x04c6, TryCatch #0 {UnsupportedOperationException -> 0x04c4, blocks: (B:3:0x0009, B:5:0x0010, B:6:0x001c, B:7:0x0031, B:9:0x0045, B:11:0x004d, B:12:0x0059, B:14:0x005c, B:16:0x0064, B:27:0x0089, B:41:0x00b4, B:54:0x00d3, B:56:0x00d8, B:59:0x00e0, B:61:0x00e5, B:64:0x00ee, B:66:0x00f3, B:68:0x00f8, B:71:0x0102, B:73:0x0107, B:48:0x00c6, B:49:0x00c9, B:52:0x00ce, B:34:0x0098, B:35:0x009b, B:38:0x00a0, B:79:0x011f, B:86:0x0130, B:90:0x0142, B:92:0x0153, B:94:0x017e, B:98:0x018f, B:101:0x01aa, B:102:0x01b8, B:104:0x01c4, B:106:0x01ce, B:109:0x01d2, B:111:0x01d9, B:113:0x01df, B:115:0x01e7, B:116:0x01eb, B:117:0x0203, B:95:0x0184, B:97:0x018a, B:183:0x03cb, B:120:0x021a, B:121:0x021f, B:123:0x0223, B:124:0x0233, B:126:0x0244, B:127:0x0251, B:130:0x0267, B:131:0x026e, B:135:0x0279, B:138:0x027e, B:139:0x0285, B:140:0x0286, B:182:0x03c8, B:190:0x03e1, B:191:0x03e4, B:192:0x03e5, B:193:0x03ec, B:194:0x03ed, B:196:0x03f6, B:198:0x03fe, B:201:0x0407, B:202:0x040c, B:204:0x0410, B:205:0x0420, B:207:0x0470, B:210:0x047c, B:212:0x048a, B:214:0x04ae, B:215:0x04ba, B:75:0x010c, B:77:0x0114), top: B:237:0x0009 }] */
    /* JADX WARN: Type inference failed for: r20v0, types: [lru] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r4v11, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v31, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void u(InputStream inputStream) {
        boolean z;
        int i2;
        int i3;
        int iJ;
        int i4;
        String str;
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        String strExtractMetadata4;
        String strExtractMetadata5;
        int i5;
        int i6;
        int i7;
        lro lroVar;
        lro lroVar2;
        int i8;
        short s;
        boolean z2;
        int i9 = 0;
        while (true) {
            try {
                try {
                    try {
                        int length = l.length;
                        if (i9 >= 10) {
                            break;
                        }
                        this.ak[i9] = new HashMap();
                        i9++;
                    } catch (UnsupportedOperationException e2) {
                        e = e2;
                        if (a) {
                            Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                        }
                        if (z) {
                            return;
                        } else {
                            return;
                        }
                    }
                } finally {
                    n();
                    if (a) {
                        w();
                    }
                }
            } catch (IOException e3) {
                e = e3;
                if (a) {
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr2 = d;
            int length2 = bArr2.length;
            lro lroVar3 = null;
            if (i10 >= 3) {
                i2 = 3;
                i3 = 1;
                iJ = 4;
                break;
            }
            i2 = 3;
            if (bArr[i10] != bArr2[i10]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                int i11 = 0;
                while (true) {
                    if (i11 >= bytes.length) {
                        i3 = 1;
                        iJ = 9;
                        break;
                    }
                    i3 = 1;
                    if (bArr[i11] != bytes[i11]) {
                        iJ = J(bArr);
                        if (iJ == 0) {
                            try {
                                lroVar = new lro(bArr);
                                try {
                                    ByteOrder byteOrderK = K(lroVar);
                                    this.am = byteOrderK;
                                    lroVar.c = byteOrderK;
                                    short s2 = lroVar.readShort();
                                    z2 = s2 == 20306 || s2 == 21330;
                                    lroVar.close();
                                } catch (Exception unused) {
                                    if (lroVar != null) {
                                        lroVar.close();
                                    }
                                    try {
                                        lroVar2 = new lro(bArr);
                                    } catch (Exception unused2) {
                                        lroVar2 = null;
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                    try {
                                        ByteOrder byteOrderK2 = K(lroVar2);
                                        this.am = byteOrderK2;
                                        lroVar2.c = byteOrderK2;
                                        s = lroVar2.readShort();
                                        lroVar2.close();
                                        if (s == 85) {
                                        }
                                    } catch (Exception unused3) {
                                        if (lroVar2 != null) {
                                            lroVar2.close();
                                        }
                                        i8 = 0;
                                        while (true) {
                                            byte[] bArr3 = e;
                                            int length3 = bArr3.length;
                                            if (i8 < 8) {
                                            }
                                            i8++;
                                        }
                                        this.s = iJ;
                                        if (iJ != 4 || iJ == 9 || iJ == 13 || iJ == 14) {
                                            lro lroVar4 = new lro(bufferedInputStream);
                                            i4 = this.s;
                                            if (i4 == 4) {
                                                if (i4 != 13) {
                                                    if (i4 == 9) {
                                                        boolean z3 = a;
                                                        if (z3) {
                                                            lroVar4.toString();
                                                            Log.d("ExifInterface", "getRafAttributes starting with: ".concat(lroVar4.toString()));
                                                        }
                                                        lroVar4.b(84);
                                                        byte[] bArr4 = new byte[4];
                                                        byte[] bArr5 = new byte[4];
                                                        byte[] bArr6 = new byte[4];
                                                        lroVar4.readFully(bArr4);
                                                        lroVar4.readFully(bArr5);
                                                        lroVar4.readFully(bArr6);
                                                        int i12 = ByteBuffer.wrap(bArr4).getInt();
                                                        int i13 = ByteBuffer.wrap(bArr5).getInt();
                                                        int i14 = ByteBuffer.wrap(bArr6).getInt();
                                                        byte[] bArr7 = new byte[i13];
                                                        lroVar4.b(i12 - lroVar4.b);
                                                        lroVar4.readFully(bArr7);
                                                        o(new lro(bArr7), i12, 5);
                                                        lroVar4.b(i14 - lroVar4.b);
                                                        lroVar4.c = ByteOrder.BIG_ENDIAN;
                                                        int i15 = lroVar4.readInt();
                                                        if (z3) {
                                                            Log.d("ExifInterface", a.g(i15, "numberOfDirectoryEntry: "));
                                                        }
                                                        int i16 = 0;
                                                        while (true) {
                                                            if (i16 >= i15) {
                                                                break;
                                                            }
                                                            int unsignedShort = lroVar4.readUnsignedShort();
                                                            int unsignedShort2 = lroVar4.readUnsignedShort();
                                                            if (unsignedShort == W.a) {
                                                                short s3 = lroVar4.readShort();
                                                                short s4 = lroVar4.readShort();
                                                                lrq lrqVarJ = lrq.j(s3, this.am);
                                                                lrq lrqVarJ2 = lrq.j(s4, this.am);
                                                                HashMap[] mapArr = this.ak;
                                                                mapArr[0].put("ImageLength", lrqVarJ);
                                                                mapArr[0].put("ImageWidth", lrqVarJ2);
                                                                if (z3) {
                                                                    Log.d("ExifInterface", a.s(s4, s3, "Updated to length: ", ", width: "));
                                                                }
                                                            } else {
                                                                lroVar4.b(unsignedShort2);
                                                                i16++;
                                                            }
                                                        }
                                                    } else if (i4 == 14) {
                                                        r(lroVar4);
                                                    }
                                                } else {
                                                    p(lroVar4);
                                                }
                                            } else {
                                                o(lroVar4, 0, 0);
                                            }
                                        } else {
                                            lrt lrtVar = new lrt(bufferedInputStream);
                                            int i17 = this.s;
                                            if (i17 == 12 || i17 == 15) {
                                                int i18 = 8;
                                                ?? mediaMetadataRetriever = 28;
                                                if (Build.VERSION.SDK_INT < 28) {
                                                    throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
                                                }
                                                if (i17 == 15) {
                                                    int i19 = Build.VERSION.SDK_INT;
                                                    if (i19 < 31) {
                                                        throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
                                                    }
                                                    mediaMetadataRetriever = i19;
                                                }
                                                try {
                                                    mediaMetadataRetriever = new MediaMetadataRetriever();
                                                    try {
                                                        mediaMetadataRetriever.setDataSource(new lrn(lrtVar));
                                                        String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(33);
                                                        String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(34);
                                                        String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(26);
                                                        String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(17);
                                                        try {
                                                            if ("yes".equals(strExtractMetadata8)) {
                                                                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(29);
                                                                strExtractMetadata = mediaMetadataRetriever.extractMetadata(30);
                                                                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                                                            } else if ("yes".equals(strExtractMetadata9)) {
                                                                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(18);
                                                                String strExtractMetadata10 = mediaMetadataRetriever.extractMetadata(19);
                                                                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                                                                strExtractMetadata = strExtractMetadata10;
                                                            } else {
                                                                str = null;
                                                                strExtractMetadata = null;
                                                                strExtractMetadata2 = null;
                                                                if (str != null) {
                                                                    this.ak[0].put("ImageWidth", lrq.j(Integer.parseInt(str), this.am));
                                                                }
                                                                if (strExtractMetadata != null) {
                                                                    this.ak[0].put("ImageLength", lrq.j(Integer.parseInt(strExtractMetadata), this.am));
                                                                }
                                                                if (strExtractMetadata2 != null) {
                                                                    int i20 = Integer.parseInt(strExtractMetadata2);
                                                                    if (i20 == 90) {
                                                                        i18 = 6;
                                                                    } else if (i20 == 180) {
                                                                        i18 = i2;
                                                                    } else if (i20 != 270) {
                                                                        i18 = i3;
                                                                    }
                                                                    this.ak[0].put("Orientation", lrq.j(i18, this.am));
                                                                }
                                                                if (strExtractMetadata6 != null && strExtractMetadata7 != null) {
                                                                    int i21 = Integer.parseInt(strExtractMetadata6);
                                                                    i5 = Integer.parseInt(strExtractMetadata7);
                                                                    if (i5 > 6) {
                                                                        throw new IOException("Invalid exif length");
                                                                    }
                                                                    lrtVar.c(i21);
                                                                    byte[] bArr8 = new byte[6];
                                                                    lrtVar.readFully(bArr8);
                                                                    int i22 = i21 + 6;
                                                                    int i23 = i5 - 6;
                                                                    if (!Arrays.equals(bArr8, n)) {
                                                                        throw new IOException("Invalid identifier");
                                                                    }
                                                                    byte[] bArr9 = new byte[i23];
                                                                    lrtVar.readFully(bArr9);
                                                                    this.y = i22;
                                                                    x(bArr9, 0);
                                                                }
                                                                strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(41);
                                                                strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(42);
                                                                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                                                                    int i24 = Integer.parseInt(strExtractMetadata4);
                                                                    int i25 = Integer.parseInt(strExtractMetadata5);
                                                                    long j2 = i24;
                                                                    lrtVar.c(j2);
                                                                    byte[] bArr10 = new byte[i25];
                                                                    lrtVar.readFully(bArr10);
                                                                    this.z = new lrq(1, i25, j2, bArr10);
                                                                    this.A = i3;
                                                                }
                                                                if (a) {
                                                                    Log.d("ExifInterface", "Heif meta: " + str + "x" + strExtractMetadata + ", rotation " + strExtractMetadata2);
                                                                }
                                                            }
                                                        } catch (IOException unused4) {
                                                        }
                                                        str = strExtractMetadata3;
                                                        if (str != null) {
                                                        }
                                                        if (strExtractMetadata != null) {
                                                        }
                                                        if (strExtractMetadata2 != null) {
                                                        }
                                                        if (strExtractMetadata6 != null) {
                                                            int i212 = Integer.parseInt(strExtractMetadata6);
                                                            i5 = Integer.parseInt(strExtractMetadata7);
                                                            if (i5 > 6) {
                                                            }
                                                        }
                                                        strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(41);
                                                        strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(42);
                                                        if (strExtractMetadata4 != null) {
                                                            int i242 = Integer.parseInt(strExtractMetadata4);
                                                            int i252 = Integer.parseInt(strExtractMetadata5);
                                                            long j22 = i242;
                                                            lrtVar.c(j22);
                                                            byte[] bArr102 = new byte[i252];
                                                            lrtVar.readFully(bArr102);
                                                            this.z = new lrq(1, i252, j22, bArr102);
                                                            this.A = i3;
                                                        }
                                                        if (a) {
                                                        }
                                                    } catch (RuntimeException e4) {
                                                        throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e4);
                                                    }
                                                } finally {
                                                    try {
                                                        mediaMetadataRetriever.release();
                                                    } catch (IOException unused5) {
                                                    }
                                                }
                                            } else if (i17 == 7) {
                                                q(lrtVar);
                                                HashMap[] mapArr2 = this.ak;
                                                lrq lrqVar = (lrq) mapArr2[i3].get("MakerNote");
                                                if (lrqVar != null) {
                                                    lrt lrtVar2 = new lrt(lrqVar.d);
                                                    lrtVar2.c = this.am;
                                                    byte[] bArr11 = G;
                                                    int length4 = bArr11.length;
                                                    byte[] bArr12 = new byte[6];
                                                    lrtVar2.readFully(bArr12);
                                                    lrtVar2.c(0L);
                                                    byte[] bArr13 = H;
                                                    int length5 = bArr13.length;
                                                    byte[] bArr14 = new byte[10];
                                                    lrtVar2.readFully(bArr14);
                                                    if (Arrays.equals(bArr12, bArr11)) {
                                                        lrtVar2.c(8L);
                                                    } else if (Arrays.equals(bArr14, bArr13)) {
                                                        lrtVar2.c(12L);
                                                    }
                                                    y(lrtVar2, 6);
                                                    lrq lrqVar2 = (lrq) mapArr2[7].get("PreviewImageStart");
                                                    lrq lrqVar3 = (lrq) mapArr2[7].get("PreviewImageLength");
                                                    if (lrqVar2 != null && lrqVar3 != null) {
                                                        mapArr2[5].put("JPEGInterchangeFormat", lrqVar2);
                                                        mapArr2[5].put("JPEGInterchangeFormatLength", lrqVar3);
                                                    }
                                                    lrq lrqVar4 = (lrq) mapArr2[8].get("AspectFrame");
                                                    if (lrqVar4 != null) {
                                                        int[] iArr = (int[]) lrqVar4.l(this.am);
                                                        if (iArr == null || iArr.length != 4) {
                                                            Log.w("ExifInterface", "Invalid aspect frame values. frame=".concat(String.valueOf(Arrays.toString(iArr))));
                                                        } else {
                                                            int i26 = iArr[2];
                                                            int i27 = iArr[0];
                                                            if (i26 > i27 && (i6 = iArr[i2]) > (i7 = iArr[i3])) {
                                                                int i28 = (i26 - i27) + 1;
                                                                int i29 = (i6 - i7) + 1;
                                                                if (i28 < i29) {
                                                                    int i30 = i28 + i29;
                                                                    i29 = i30 - i29;
                                                                    i28 = i30 - i29;
                                                                }
                                                                lrq lrqVarJ3 = lrq.j(i28, this.am);
                                                                lrq lrqVarJ4 = lrq.j(i29, this.am);
                                                                mapArr2[0].put("ImageWidth", lrqVarJ3);
                                                                mapArr2[0].put("ImageLength", lrqVarJ4);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (i17 != 10) {
                                                q(lrtVar);
                                            } else {
                                                if (a) {
                                                    lrtVar.toString();
                                                    Log.d("ExifInterface", "getRw2Attributes starting with: ".concat(lrtVar.toString()));
                                                }
                                                q(lrtVar);
                                                HashMap[] mapArr3 = this.ak;
                                                lrq lrqVar5 = (lrq) mapArr3[0].get("JpgFromRaw");
                                                if (lrqVar5 != null) {
                                                    o(new lro(lrqVar5.d), (int) lrqVar5.c, 5);
                                                }
                                                lrq lrqVar6 = (lrq) mapArr3[0].get("ISO");
                                                lrq lrqVar7 = (lrq) mapArr3[i3].get("PhotographicSensitivity");
                                                if (lrqVar6 != null && lrqVar7 == null) {
                                                    mapArr3[i3].put("PhotographicSensitivity", lrqVar6);
                                                }
                                            }
                                            lrtVar.c(this.y);
                                            B(lrtVar);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        lroVar3 = lroVar2;
                                        if (lroVar3 != null) {
                                            lroVar3.close();
                                        }
                                        throw th;
                                    }
                                    this.s = iJ;
                                    if (iJ != 4) {
                                        lro lroVar42 = new lro(bufferedInputStream);
                                        i4 = this.s;
                                        if (i4 == 4) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    lroVar3 = lroVar;
                                    if (lroVar3 != null) {
                                        lroVar3.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused6) {
                                lroVar = null;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            if (!z2) {
                                lroVar2 = new lro(bArr);
                                ByteOrder byteOrderK22 = K(lroVar2);
                                this.am = byteOrderK22;
                                lroVar2.c = byteOrderK22;
                                s = lroVar2.readShort();
                                lroVar2.close();
                                if (s == 85) {
                                    i8 = 0;
                                    while (true) {
                                        byte[] bArr32 = e;
                                        int length32 = bArr32.length;
                                        if (i8 < 8) {
                                            iJ = 13;
                                            break;
                                        }
                                        if (bArr[i8] != bArr32[i8]) {
                                            int i31 = 0;
                                            while (true) {
                                                byte[] bArr15 = I;
                                                int length6 = bArr15.length;
                                                if (i31 >= 4) {
                                                    int i32 = 0;
                                                    while (true) {
                                                        byte[] bArr16 = J;
                                                        int length7 = bArr16.length;
                                                        if (i32 >= 4) {
                                                            iJ = 14;
                                                            break;
                                                        }
                                                        int length8 = bArr15.length;
                                                        if (bArr[i32 + 8] != bArr16[i32]) {
                                                            break;
                                                        } else {
                                                            i32++;
                                                        }
                                                    }
                                                } else if (bArr[i31] != bArr15[i31]) {
                                                    break;
                                                } else {
                                                    i31++;
                                                }
                                            }
                                            iJ = 0;
                                        } else {
                                            i8++;
                                        }
                                    }
                                } else {
                                    iJ = 10;
                                }
                            } else {
                                iJ = 7;
                            }
                        }
                    } else {
                        i11++;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v(lro lroVar) throws IOException {
        ByteOrder byteOrderK = K(lroVar);
        this.am = byteOrderK;
        lroVar.c = byteOrderK;
        int unsignedShort = lroVar.readUnsignedShort();
        int i2 = this.s;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: ".concat(String.valueOf(Integer.toHexString(unsignedShort))));
        }
        int i3 = lroVar.readInt();
        if (i3 < 8) {
            throw new IOException(a.g(i3, "Invalid first Ifd offset: "));
        }
        int i4 = i3 - 8;
        if (i4 > 0) {
            lroVar.b(i4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void w() {
        for (int i2 = 0; i2 < 10; i2++) {
            StringBuilder sb = new StringBuilder("The size of tag group[");
            sb.append(i2);
            sb.append("]: ");
            HashMap[] mapArr = this.ak;
            sb.append(mapArr[i2].size());
            Log.d("ExifInterface", sb.toString());
            for (Map.Entry entry : mapArr[i2].entrySet()) {
                lrq lrqVar = (lrq) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + lrqVar.toString() + ", tagValue: '" + lrqVar.m(this.am) + "'");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x(byte[] bArr, int i2) throws IOException {
        lrt lrtVar = new lrt(bArr);
        v(lrtVar);
        y(lrtVar, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void y(lrt lrtVar, int i2) throws IOException {
        short s;
        int i3;
        short s2;
        int[] iArr;
        int i4;
        long j2;
        boolean z;
        short s3;
        boolean z2;
        int i5;
        long j3;
        int i6;
        int unsignedShort;
        long jA;
        int i7;
        int i8;
        String str;
        int i9 = i2;
        Integer numValueOf = Integer.valueOf(lrtVar.b);
        Set set = this.al;
        set.add(numValueOf);
        short s4 = lrtVar.readShort();
        boolean z3 = a;
        if (z3) {
            Log.d("ExifInterface", a.g(s4, "numberOfDirectoryEntry: "));
        }
        if (s4 > 0) {
            short s5 = 0;
            while (s5 < s4) {
                int unsignedShort2 = lrtVar.readUnsignedShort();
                int unsignedShort3 = lrtVar.readUnsignedShort();
                int i10 = lrtVar.readInt();
                long j4 = lrtVar.b;
                HashMap map = ac[i9];
                Integer numValueOf2 = Integer.valueOf(unsignedShort2);
                lrr lrrVar = (lrr) map.get(numValueOf2);
                if (z3) {
                    Integer numValueOf3 = Integer.valueOf(i9);
                    if (lrrVar != null) {
                        i3 = 3;
                        str = lrrVar.b;
                    } else {
                        i3 = 3;
                        str = null;
                    }
                    Integer numValueOf4 = Integer.valueOf(unsignedShort3);
                    Integer numValueOf5 = Integer.valueOf(i10);
                    s = s4;
                    Object[] objArr = new Object[5];
                    objArr[0] = numValueOf3;
                    objArr[1] = numValueOf2;
                    objArr[2] = str;
                    objArr[i3] = numValueOf4;
                    objArr[4] = numValueOf5;
                    Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
                } else {
                    s = s4;
                    i3 = 3;
                }
                if (lrrVar != null) {
                    if (unsignedShort3 > 0) {
                        int[] iArr2 = j;
                        int length = iArr2.length;
                        if (unsignedShort3 < 14) {
                            int i11 = lrrVar.c;
                            if (i11 == 7 || unsignedShort3 == 7 || i11 == unsignedShort3) {
                                iArr = iArr2;
                                i4 = 7;
                            } else {
                                int i12 = lrrVar.d;
                                iArr = iArr2;
                                if (i12 != unsignedShort3) {
                                    if (i11 != 4) {
                                        if (i12 == 4) {
                                            i12 = 4;
                                            if (unsignedShort3 != i3) {
                                            }
                                        }
                                        if (i11 == 9) {
                                            if (z3) {
                                            }
                                        } else if (z3) {
                                        }
                                    } else if (unsignedShort3 != i3) {
                                        if ((i11 == 9 && i12 != 9) || unsignedShort3 != 8) {
                                            if (z3) {
                                                Log.d("ExifInterface", "Skip the tag entry since data format (" + i[unsignedShort3] + ") is unexpected for tag: " + lrrVar.b);
                                            }
                                        }
                                    }
                                    long j5 = j4 + 4;
                                    if (z) {
                                        s3 = s2;
                                        if (j2 > 4) {
                                            int i13 = lrtVar.readInt();
                                            z2 = z3;
                                            if (z3) {
                                                Log.d("ExifInterface", a.g(i13, "seek to data offset: "));
                                            }
                                            j3 = j5;
                                            if (this.s == 7) {
                                                String str2 = lrrVar.b;
                                                if ("MakerNote".equals(str2)) {
                                                    this.ap = i13;
                                                } else {
                                                    if (i9 == 6) {
                                                        if ("ThumbnailImage".equals(str2)) {
                                                            this.aq = i13;
                                                            this.ar = i10;
                                                            lrq lrqVarJ = lrq.j(6, this.am);
                                                            lrq lrqVarF = lrq.f(this.aq, this.am);
                                                            i5 = i10;
                                                            lrq lrqVarF2 = lrq.f(this.ar, this.am);
                                                            HashMap[] mapArr = this.ak;
                                                            mapArr[4].put("Compression", lrqVarJ);
                                                            mapArr[4].put("JPEGInterchangeFormat", lrqVarF);
                                                            mapArr[4].put("JPEGInterchangeFormatLength", lrqVarF2);
                                                        } else {
                                                            i5 = i10;
                                                        }
                                                        i8 = 6;
                                                    }
                                                    lrtVar.c(i13);
                                                    i6 = i8;
                                                }
                                                i5 = i10;
                                                i8 = i2;
                                                lrtVar.c(i13);
                                                i6 = i8;
                                            } else {
                                                i5 = i10;
                                                i8 = i2;
                                                lrtVar.c(i13);
                                                i6 = i8;
                                            }
                                        } else {
                                            z2 = z3;
                                            i5 = i10;
                                            j3 = j5;
                                            i6 = i2;
                                        }
                                        Integer num = (Integer) af.get(numValueOf2);
                                        if (z2) {
                                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                                        }
                                        if (num != null) {
                                            if (unsignedShort3 != 3) {
                                                if (unsignedShort3 == 4) {
                                                    jA = lrtVar.a();
                                                } else if (unsignedShort3 == 8) {
                                                    unsignedShort = lrtVar.readShort();
                                                } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                                                    unsignedShort = lrtVar.readInt();
                                                } else {
                                                    jA = -1;
                                                }
                                                if (z2) {
                                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jA), lrrVar.b));
                                                }
                                                if (jA > 0 || ((i7 = lrtVar.d) != -1 && jA >= i7)) {
                                                    if (z2) {
                                                        String strU = a.u(jA, "Skip jump into the IFD since its offset is invalid: ");
                                                        if (lrtVar.d != -1) {
                                                            strU = strU + " (total length: " + lrtVar.d + ")";
                                                        }
                                                        Log.d("ExifInterface", strU);
                                                    }
                                                } else if (!set.contains(Integer.valueOf((int) jA))) {
                                                    lrtVar.c(jA);
                                                    y(lrtVar, num.intValue());
                                                } else if (z2) {
                                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jA + ")");
                                                }
                                                lrtVar.c(j3);
                                            } else {
                                                unsignedShort = lrtVar.readUnsignedShort();
                                            }
                                            jA = unsignedShort;
                                            if (z2) {
                                            }
                                            if (jA > 0) {
                                                if (z2) {
                                                }
                                                lrtVar.c(j3);
                                            }
                                        } else {
                                            long j6 = j3;
                                            int i14 = lrtVar.b + this.y;
                                            byte[] bArr = new byte[(int) j2];
                                            lrtVar.readFully(bArr);
                                            lrq lrqVar = new lrq(unsignedShort3, i5, i14, bArr);
                                            HashMap map2 = this.ak[i6];
                                            String str3 = lrrVar.b;
                                            map2.put(str3, lrqVar);
                                            if ("DNGVersion".equals(str3)) {
                                                this.s = 3;
                                            }
                                            if ((("Make".equals(str3) || "Model".equals(str3)) && lrqVar.m(this.am).contains("PENTAX")) || ("Compression".equals(str3) && lrqVar.b(this.am) == 65535)) {
                                                this.s = 8;
                                            }
                                            if (lrtVar.b != j6) {
                                                lrtVar.c(j6);
                                            }
                                        }
                                    } else {
                                        lrtVar.c(j5);
                                        s3 = s2;
                                        z2 = z3;
                                    }
                                    s5 = (short) (s3 + 1);
                                    i9 = i2;
                                    s4 = s;
                                    z3 = z2;
                                }
                                i4 = 7;
                            }
                            if (unsignedShort3 == i4) {
                                unsignedShort3 = i11;
                            }
                            s2 = s5;
                            j2 = iArr[unsignedShort3] * i10;
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3) {
                                    Log.d("ExifInterface", a.g(i10, "Skip the tag entry since the number of components is invalid: "));
                                }
                                z = false;
                                long j52 = j4 + 4;
                                if (z) {
                                }
                                s5 = (short) (s3 + 1);
                                i9 = i2;
                                s4 = s;
                                z3 = z2;
                            } else {
                                z = true;
                                long j522 = j4 + 4;
                                if (z) {
                                }
                                s5 = (short) (s3 + 1);
                                i9 = i2;
                                s4 = s;
                                z3 = z2;
                            }
                        }
                    }
                    s2 = s5;
                    if (z3) {
                        Log.d("ExifInterface", a.g(unsignedShort3, "Skip the tag entry since data format is invalid: "));
                    }
                    j2 = 0;
                    z = false;
                    long j5222 = j4 + 4;
                    if (z) {
                    }
                    s5 = (short) (s3 + 1);
                    i9 = i2;
                    s4 = s;
                    z3 = z2;
                } else if (z3) {
                    Log.d("ExifInterface", a.g(unsignedShort2, "Skip the tag entry since tag number is not defined: "));
                }
                s2 = s5;
                j2 = 0;
                z = false;
                long j52222 = j4 + 4;
                if (z) {
                }
                s5 = (short) (s3 + 1);
                i9 = i2;
                s4 = s;
                z3 = z2;
            }
            boolean z4 = z3;
            int i15 = lrtVar.readInt();
            if (z4) {
                Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i15)));
            }
            long j7 = i15;
            if (j7 <= 0) {
                if (z4) {
                    Log.d("ExifInterface", a.g(i15, "Stop reading file since a wrong offset may cause an infinite loop: "));
                }
            } else {
                if (set.contains(Integer.valueOf(i15))) {
                    if (z4) {
                        Log.d("ExifInterface", a.g(i15, "Stop reading file since re-reading an IFD may cause an infinite loop: "));
                        return;
                    }
                    return;
                }
                lrtVar.c(j7);
                HashMap[] mapArr2 = this.ak;
                if (mapArr2[4].isEmpty()) {
                    y(lrtVar, 4);
                } else if (mapArr2[5].isEmpty()) {
                    y(lrtVar, 5);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void z(String str) {
        int i2 = 0;
        while (true) {
            int length = l.length;
            if (i2 >= 10) {
                return;
            }
            this.ak[i2].remove(str);
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double b(String str, double d2) {
        lrq lrqVarM = m(str);
        if (lrqVarM != null) {
            try {
                return lrqVarM.a(this.am);
            } catch (NumberFormatException unused) {
            }
        }
        return d2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(String str, int i2) {
        lrq lrqVarM = m(str);
        if (lrqVarM != null) {
            try {
                return lrqVarM.b(this.am);
            } catch (NumberFormatException unused) {
            }
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0310  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(lrp lrpVar) throws IOException {
        int i2;
        char c2;
        char c3;
        Iterator it;
        lrr[][] lrrVarArr = l;
        int length = lrrVarArr.length;
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        lrr[] lrrVarArr2 = ab;
        int length2 = lrrVarArr2.length;
        for (int i3 = 0; i3 < 6; i3++) {
            z(lrrVarArr2[i3].b);
        }
        if (this.t) {
            if (this.u) {
                z("StripOffsets");
                z("StripByteCounts");
            } else {
                z("JPEGInterchangeFormat");
                z("JPEGInterchangeFormatLength");
            }
        }
        int i4 = 0;
        while (true) {
            int length3 = lrrVarArr.length;
            if (i4 >= 10) {
                break;
            }
            Iterator it2 = this.ak[i4].entrySet().iterator();
            while (it2.hasNext()) {
                if (((Map.Entry) it2.next()).getValue() == null) {
                    it2.remove();
                }
            }
            i4++;
        }
        HashMap[] mapArr = this.ak;
        if (mapArr[1].isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            mapArr[0].put(lrrVarArr2[1].b, lrq.f(0L, this.am));
        }
        if (mapArr[2].isEmpty()) {
            c2 = 2;
        } else {
            c2 = 2;
            mapArr[i2].put(lrrVarArr2[2].b, lrq.f(0L, this.am));
        }
        if (mapArr[3].isEmpty()) {
            c3 = 3;
        } else {
            c3 = 3;
            mapArr[1].put(lrrVarArr2[3].b, lrq.f(0L, this.am));
        }
        int i5 = 4;
        if (this.t) {
            if (this.u) {
                mapArr[4].put("StripOffsets", lrq.j(i2, this.am));
                mapArr[4].put("StripByteCounts", lrq.j(this.ao, this.am));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", lrq.f(0L, this.am));
                mapArr[4].put("JPEGInterchangeFormatLength", lrq.f(this.ao, this.am));
            }
        }
        int i6 = 0;
        while (true) {
            int length4 = lrrVarArr.length;
            if (i6 >= 10) {
                break;
            }
            Iterator it3 = mapArr[i6].entrySet().iterator();
            int i7 = 0;
            while (it3.hasNext()) {
                int iC = ((lrq) ((Map.Entry) it3.next()).getValue()).c();
                if (iC > 4) {
                    i7 += iC;
                }
            }
            iArr2[i6] = iArr2[i6] + i7;
            i6++;
        }
        int size = 8;
        int i8 = 0;
        while (true) {
            int length5 = lrrVarArr.length;
            if (i8 >= 10) {
                break;
            }
            if (!mapArr[i8].isEmpty()) {
                iArr[i8] = size;
                size += (mapArr[i8].size() * 12) + 6 + iArr2[i8];
            }
            i8++;
        }
        if (this.t) {
            if (this.u) {
                mapArr[4].put("StripOffsets", lrq.j(size, this.am));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", lrq.f(size, this.am));
            }
            this.an = size;
            size += this.ao;
        }
        if (this.s == 4) {
            size += 8;
        }
        if (a) {
            int i9 = 0;
            while (true) {
                int length6 = lrrVarArr.length;
                if (i9 >= 10) {
                    break;
                }
                Integer numValueOf = Integer.valueOf(i9);
                Integer numValueOf2 = Integer.valueOf(iArr[i9]);
                Integer numValueOf3 = Integer.valueOf(mapArr[i9].size());
                Integer numValueOf4 = Integer.valueOf(iArr2[i9]);
                Integer numValueOf5 = Integer.valueOf(size);
                Object[] objArr = new Object[5];
                objArr[0] = numValueOf;
                objArr[1] = numValueOf2;
                objArr[c2] = numValueOf3;
                objArr[c3] = numValueOf4;
                objArr[4] = numValueOf5;
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", objArr));
                i9++;
            }
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(lrrVarArr2[1].b, lrq.f(iArr[1], this.am));
        }
        if (!mapArr[c2].isEmpty()) {
            mapArr[0].put(lrrVarArr2[c2].b, lrq.f(iArr[c2], this.am));
        }
        if (!mapArr[c3].isEmpty()) {
            mapArr[1].put(lrrVarArr2[c3].b, lrq.f(iArr[c3], this.am));
        }
        int i10 = this.s;
        if (i10 == 4) {
            if (size > 65535) {
                throw new IllegalStateException(a.e(size, "Size of exif data (", " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            lrpVar.e(size);
            lrpVar.write(n);
        } else if (i10 == 13) {
            lrpVar.b(size);
            lrpVar.b(1700284774);
        } else if (i10 == 14) {
            lrpVar.write(K);
            lrpVar.b(size);
        }
        int size2 = lrpVar.a.size();
        lrpVar.c(this.am == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        lrpVar.b = this.am;
        lrpVar.e(42);
        lrpVar.d(8L);
        int i11 = 0;
        while (true) {
            int length7 = lrrVarArr.length;
            if (i11 >= 10) {
                break;
            }
            if (!mapArr[i11].isEmpty()) {
                lrpVar.e(mapArr[i11].size());
                int size3 = iArr[i11] + 2 + (mapArr[i11].size() * 12) + i5;
                for (Map.Entry entry : mapArr[i11].entrySet()) {
                    int i12 = ((lrr) ad[i11].get(entry.getKey())).a;
                    lrq lrqVar = (lrq) entry.getValue();
                    int iC2 = lrqVar.c();
                    lrpVar.e(i12);
                    lrpVar.e(lrqVar.a);
                    lrpVar.b(lrqVar.b);
                    if (iC2 > i5) {
                        lrpVar.d(size3);
                        size3 += iC2;
                    } else {
                        lrpVar.write(lrqVar.d);
                        if (iC2 < i5) {
                            while (iC2 < i5) {
                                lrpVar.a(0);
                                iC2++;
                            }
                        }
                    }
                }
                if (i11 != 0) {
                    lrpVar.d(0L);
                    it = mapArr[i11].entrySet().iterator();
                    while (it.hasNext()) {
                        byte[] bArr = ((lrq) ((Map.Entry) it.next()).getValue()).d;
                        int length8 = bArr.length;
                        if (length8 > i5) {
                            lrpVar.write(bArr, 0, length8);
                            i5 = 4;
                        }
                    }
                } else if (mapArr[i5].isEmpty()) {
                    i11 = 0;
                    lrpVar.d(0L);
                    it = mapArr[i11].entrySet().iterator();
                    while (it.hasNext()) {
                    }
                } else {
                    lrpVar.d(iArr[i5]);
                    i11 = 0;
                    it = mapArr[i11].entrySet().iterator();
                    while (it.hasNext()) {
                    }
                }
            }
            i11++;
            i5 = 4;
        }
        if (this.t) {
            lrpVar.write(j());
        }
        if (this.s == 14 && size % 2 == 1) {
            lrpVar.a(0);
        }
        lrpVar.b = ByteOrder.BIG_ENDIAN;
        return size2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        lrq lrqVarM = m(str);
        if (lrqVarM == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!ae.contains(str)) {
                return lrqVarM.m(this.am);
            }
            try {
                return Double.toString(lrqVarM.a(this.am));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i2 = lrqVarM.a;
        if (i2 != 5 && i2 != 10) {
            Log.w("ExifInterface", a.g(i2, "GPS Timestamp format is not rational. format="));
            return null;
        }
        lrs[] lrsVarArr = (lrs[]) lrqVarM.l(this.am);
        if (lrsVarArr == null || lrsVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=".concat(String.valueOf(Arrays.toString(lrsVarArr))));
            return null;
        }
        lrs lrsVar = lrsVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (lrsVar.a / lrsVar.b));
        lrs lrsVar2 = lrsVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (lrsVar2.a / lrsVar2.b));
        lrs lrsVar3 = lrsVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (lrsVar3.a / lrsVar3.b)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ec A[Catch: all -> 0x01ff, Exception -> 0x0202, TryCatch #5 {Exception -> 0x0202, all -> 0x01ff, blocks: (B:7:0x003e, B:9:0x004b, B:11:0x005b, B:12:0x005d, B:70:0x01d1, B:72:0x01ec, B:73:0x01f5, B:15:0x006c, B:17:0x007b, B:19:0x0083, B:21:0x0087, B:23:0x00a0, B:24:0x00a5, B:25:0x00a7, B:28:0x00b3, B:29:0x00b7, B:30:0x00bc, B:31:0x00c8, B:33:0x00d0, B:37:0x00df, B:39:0x00e7, B:41:0x00eb, B:43:0x00fc, B:45:0x010e, B:60:0x0161, B:62:0x016d, B:63:0x0174, B:65:0x01ae, B:69:0x01ca, B:66:0x01ba, B:68:0x01c2, B:46:0x011f, B:47:0x0126, B:48:0x0127, B:50:0x0133, B:52:0x0139, B:56:0x0150, B:57:0x0153, B:58:0x015a), top: B:92:0x003e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        char c2;
        int i2;
        int i3;
        int i4;
        int i5;
        int iD;
        if (a) {
            Log.d("ExifInterface", a.j(outputStream, inputStream, "saveWebpAttributes starting with (inputStream: ", ", outputStream: ", ")"));
        }
        lro lroVar = new lro(inputStream, ByteOrder.LITTLE_ENDIAN);
        lrp lrpVar = new lrp(outputStream, ByteOrder.LITTLE_ENDIAN);
        int length = I.length;
        lrv.c(lroVar, lrpVar, 4);
        int i6 = lroVar.readInt();
        int length2 = J.length;
        lroVar.b(4);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            lrp lrpVar2 = new lrp(byteArrayOutputStream, ByteOrder.LITTLE_ENDIAN);
            int i7 = this.y;
            if (i7 != 0) {
                lrv.c(lroVar, lrpVar2, i7 - 20);
                lroVar.b(4);
                int i8 = lroVar.readInt();
                if (i8 % 2 != 0) {
                    i8++;
                }
                lroVar.b(i8);
                iD = d(lrpVar2);
            } else {
                byte[] bArr = new byte[4];
                lroVar.readFully(bArr);
                byte[] bArr2 = M;
                if (!Arrays.equals(bArr, bArr2)) {
                    byte[] bArr3 = O;
                    if (!Arrays.equals(bArr, bArr3) && !Arrays.equals(bArr, N)) {
                        iD = -1;
                        i2 = -1;
                        lrv.c(lroVar, lrpVar2, (i6 + 8) - lroVar.b);
                        int size = byteArrayOutputStream.size();
                        byte[] bArr4 = J;
                        int length3 = bArr4.length;
                        lrpVar.b(size + 4);
                        lrpVar.write(bArr4);
                        if (iD != i2) {
                            this.y = lrpVar.a.size() + iD;
                        }
                        byteArrayOutputStream.writeTo(lrpVar);
                        lrv.f(lroVar, lrpVar);
                        lrv.b(byteArrayOutputStream);
                    }
                    int i9 = lroVar.readInt();
                    int i10 = i9 % 2 == 1 ? i9 + 1 : i9;
                    byte[] bArr5 = new byte[3];
                    boolean z = true;
                    if (Arrays.equals(bArr, bArr3)) {
                        lroVar.readFully(bArr5);
                        byte[] bArr6 = new byte[3];
                        lroVar.readFully(bArr6);
                        c2 = 0;
                        if (!Arrays.equals(L, bArr6)) {
                            throw new IOException("Error checking VP8 signature");
                        }
                        i3 = lroVar.readInt();
                        i5 = i3 & 16383;
                        i2 = -1;
                        i4 = (i3 >> 16) & 16383;
                        i10 -= 10;
                        z = false;
                    } else {
                        c2 = 0;
                        i2 = -1;
                        if (!Arrays.equals(bArr, N)) {
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        } else {
                            if (lroVar.readByte() != 47) {
                                throw new IOException("Error checking VP8L signature");
                            }
                            i3 = lroVar.readInt();
                            i5 = (i3 & 16383) + 1;
                            i4 = ((i3 >>> 14) & 16383) + 1;
                            if ((i3 & VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES) == 0) {
                                z = false;
                            }
                            i10 -= 5;
                        }
                    }
                    lrpVar2.write(bArr2);
                    lrpVar2.b(10);
                    byte[] bArr7 = new byte[10];
                    if (z) {
                        bArr7[c2] = (byte) (bArr7[c2] | 16);
                    }
                    bArr7[c2] = (byte) (bArr7[c2] | 8);
                    int i11 = i5 - 1;
                    int i12 = i4 - 1;
                    bArr7[4] = (byte) i11;
                    bArr7[5] = (byte) (i11 >> 8);
                    bArr7[6] = (byte) (i11 >> 16);
                    bArr7[7] = (byte) i12;
                    bArr7[8] = (byte) (i12 >> 8);
                    bArr7[9] = (byte) (i12 >> 16);
                    lrpVar2.write(bArr7);
                    lrpVar2.write(bArr);
                    lrpVar2.b(i9);
                    if (Arrays.equals(bArr, bArr3)) {
                        lrpVar2.write(bArr5);
                        lrpVar2.write(L);
                        lrpVar2.b(i3);
                    } else if (Arrays.equals(bArr, N)) {
                        lrpVar2.write(47);
                        lrpVar2.b(i3);
                    }
                    lrv.c(lroVar, lrpVar2, i10);
                    iD = d(lrpVar2);
                    lrv.c(lroVar, lrpVar2, (i6 + 8) - lroVar.b);
                    int size2 = byteArrayOutputStream.size();
                    byte[] bArr42 = J;
                    int length32 = bArr42.length;
                    lrpVar.b(size2 + 4);
                    lrpVar.write(bArr42);
                    if (iD != i2) {
                    }
                    byteArrayOutputStream.writeTo(lrpVar);
                    lrv.f(lroVar, lrpVar);
                    lrv.b(byteArrayOutputStream);
                }
                int i13 = lroVar.readInt();
                byte[] bArr8 = new byte[i13 % 2 == 1 ? i13 + 1 : i13];
                lroVar.readFully(bArr8);
                byte b2 = (byte) (bArr8[0] | 8);
                bArr8[0] = b2;
                int i14 = 1 & (b2 >> 1);
                lrpVar2.write(bArr2);
                lrpVar2.b(i13);
                lrpVar2.write(bArr8);
                if (i14 != 0) {
                    L(lroVar, lrpVar2, P, null);
                    while (true) {
                        byte[] bArr9 = new byte[4];
                        try {
                            lroVar.readFully(bArr9);
                            if (!Arrays.equals(bArr9, Q)) {
                                break;
                            } else {
                                I(lroVar, lrpVar2, bArr9);
                            }
                        } catch (EOFException unused) {
                        }
                    }
                    iD = d(lrpVar2);
                } else {
                    L(lroVar, lrpVar2, O, N);
                    iD = d(lrpVar2);
                }
            }
            i2 = -1;
            lrv.c(lroVar, lrpVar2, (i6 + 8) - lroVar.b);
            int size22 = byteArrayOutputStream.size();
            byte[] bArr422 = J;
            int length322 = bArr422.length;
            lrpVar.b(size22 + 4);
            lrpVar.write(bArr422);
            if (iD != i2) {
            }
            byteArrayOutputStream.writeTo(lrpVar);
            lrv.f(lroVar, lrpVar);
            lrv.b(byteArrayOutputStream);
        } catch (Exception e3) {
            e = e3;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            lrv.b(byteArrayOutputStream2);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0152, code lost:
    
        if (r7 != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019c, code lost:
    
        if (r3 == false) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, String str2) {
        lrr lrrVar;
        int i2;
        String str3;
        String str4;
        double d2;
        long j2;
        String str5;
        lrs lrsVar;
        long j3;
        long j4;
        String str6 = str;
        String strReplaceAll = str2;
        if (str6 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        String str7 = "ExifInterface";
        if ("ISOSpeedRatings".equals(str6)) {
            if (a) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str6 = "PhotographicSensitivity";
        }
        if (strReplaceAll != null) {
            String str8 = " : ";
            if (ae.contains(str6) && !strReplaceAll.contains("/")) {
                try {
                    d2 = Double.parseDouble(strReplaceAll);
                    j2 = 1;
                } catch (NumberFormatException unused) {
                    str3 = "ExifInterface";
                    str4 = " : ";
                }
                try {
                    if (d2 >= 9.223372036854776E18d || d2 <= -9.223372036854776E18d) {
                        str3 = "ExifInterface";
                        str5 = " : ";
                        lrsVar = new lrs(d2 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
                    } else {
                        double dAbs = Math.abs(d2);
                        long j5 = 0;
                        long j6 = 1;
                        double d3 = dAbs;
                        long j7 = 0;
                        while (true) {
                            double d4 = d3 % 1.0d;
                            long j8 = (long) (d3 - d4);
                            str3 = str7;
                            j3 = (j8 * j2) + j7;
                            j4 = (j8 * j5) + j6;
                            d3 = 1.0d / d4;
                            str5 = str8;
                            if (Math.abs(dAbs - (j3 / j4)) <= 1.0E-8d * dAbs) {
                                break;
                            }
                            j7 = j2;
                            str8 = str5;
                            j2 = j3;
                            j6 = j5;
                            str7 = str3;
                            j5 = j4;
                        }
                        if (d2 < 0.0d) {
                            j3 = -j3;
                        }
                        lrsVar = new lrs(j3, j4);
                    }
                    strReplaceAll = lrsVar.toString();
                    str7 = str3;
                } catch (NumberFormatException unused2) {
                    str4 = str5;
                    Log.w(str3, a.n(strReplaceAll, str6, "Invalid value for ", str4));
                    return;
                }
            } else if (str6.equals("GPSTimeStamp")) {
                Matcher matcher = ag.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", a.n(strReplaceAll, str6, "Invalid value for ", " : "));
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str6) || "DateTimeOriginal".equals(str6) || "DateTimeDigitized".equals(str6)) {
                boolean zFind = ah.matcher(strReplaceAll).find();
                boolean zFind2 = ai.matcher(strReplaceAll).find();
                if (strReplaceAll.length() == 19) {
                    if (zFind) {
                        if (zFind2) {
                        }
                    }
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
                Log.w("ExifInterface", a.n(strReplaceAll, str6, "Invalid value for ", " : "));
                return;
            }
        }
        int i3 = 0;
        if ("Xmp".equals(str6)) {
            HashMap[] mapArr = this.ak;
            boolean z = mapArr[0].containsKey("Xmp") || mapArr[5].containsKey("Xmp");
            int iK = k(this.s);
            if (iK == 2) {
                if (this.z == null && z) {
                    z = true;
                    iK = 2;
                }
                this.z = strReplaceAll != null ? lrq.d(strReplaceAll) : null;
                return;
            }
            if (iK == 3) {
            }
        }
        int i4 = 0;
        while (true) {
            int length = l.length;
            if (i4 >= 10) {
                return;
            }
            int i5 = 4;
            if (i4 != 4) {
                lrrVar = (lrr) ad[i4].get(str6);
                if (lrrVar == null) {
                    i2 = i3;
                    i5 = i4;
                } else {
                    if (strReplaceAll == null) {
                        this.ak[i4].remove(str6);
                    } else {
                        Pair pairL = l(strReplaceAll);
                        int iIntValue = ((Integer) pairL.first).intValue();
                        int i6 = lrrVar.c;
                        if (i6 == iIntValue || i6 == ((Integer) pairL.second).intValue()) {
                            switch (i6) {
                                case 1:
                                    i2 = i3;
                                    this.ak[i4].put(str6, lrq.d(strReplaceAll));
                                    break;
                                case 2:
                                case 7:
                                    i2 = i3;
                                    this.ak[i4].put(str6, lrq.e(strReplaceAll));
                                    break;
                                case 3:
                                    i2 = i3;
                                    String[] strArrSplit = strReplaceAll.split(",", -1);
                                    int[] iArr = new int[strArrSplit.length];
                                    for (int i7 = i2; i7 < strArrSplit.length; i7++) {
                                        iArr[i7] = Integer.parseInt(strArrSplit[i7]);
                                    }
                                    this.ak[i4].put(str6, lrq.k(iArr, this.am));
                                    break;
                                case 4:
                                    i2 = i3;
                                    String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                    long[] jArr = new long[strArrSplit2.length];
                                    for (int i8 = i2; i8 < strArrSplit2.length; i8++) {
                                        jArr[i8] = Long.parseLong(strArrSplit2[i8]);
                                    }
                                    this.ak[i4].put(str6, lrq.g(jArr, this.am));
                                    break;
                                case 5:
                                    i2 = i3;
                                    String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                    lrs[] lrsVarArr = new lrs[strArrSplit3.length];
                                    for (int i9 = i2; i9 < strArrSplit3.length; i9++) {
                                        String[] strArrSplit4 = strArrSplit3[i9].split("/", -1);
                                        lrsVarArr[i9] = new lrs((long) Double.parseDouble(strArrSplit4[i2]), (long) Double.parseDouble(strArrSplit4[1]));
                                    }
                                    this.ak[i4].put(str6, lrq.i(lrsVarArr, this.am));
                                    break;
                                case 6:
                                case 8:
                                default:
                                    i2 = i3;
                                    if (a) {
                                        Log.d(str7, a.g(i6, "Data format isn't one of expected formats: "));
                                        break;
                                    }
                                    break;
                                case 9:
                                    i2 = i3;
                                    String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                    int length2 = strArrSplit5.length;
                                    int[] iArr2 = new int[length2];
                                    for (int i10 = i2; i10 < strArrSplit5.length; i10++) {
                                        iArr2[i10] = Integer.parseInt(strArrSplit5[i10]);
                                    }
                                    HashMap map = this.ak[i4];
                                    ByteOrder byteOrder = this.am;
                                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[j[9] * length2]);
                                    byteBufferWrap.order(byteOrder);
                                    for (int i11 = i2; i11 < length2; i11++) {
                                        byteBufferWrap.putInt(iArr2[i11]);
                                    }
                                    map.put(str6, new lrq(9, length2, byteBufferWrap.array()));
                                    break;
                                case 10:
                                    String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                    int length3 = strArrSplit6.length;
                                    lrs[] lrsVarArr2 = new lrs[length3];
                                    int i12 = i3;
                                    while (i12 < strArrSplit6.length) {
                                        String[] strArrSplit7 = strArrSplit6[i12].split("/", -1);
                                        int i13 = i3;
                                        lrs[] lrsVarArr3 = lrsVarArr2;
                                        lrsVarArr3[i12] = new lrs((long) Double.parseDouble(strArrSplit7[i13]), (long) Double.parseDouble(strArrSplit7[1]));
                                        i12++;
                                        i3 = i13;
                                        strArrSplit6 = strArrSplit6;
                                        lrsVarArr2 = lrsVarArr3;
                                    }
                                    i2 = i3;
                                    lrs[] lrsVarArr4 = lrsVarArr2;
                                    HashMap map2 = this.ak[i4];
                                    ByteOrder byteOrder2 = this.am;
                                    ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(new byte[j[10] * length3]);
                                    byteBufferWrap2.order(byteOrder2);
                                    for (int i14 = i2; i14 < length3; i14++) {
                                        lrs lrsVar2 = lrsVarArr4[i14];
                                        byteBufferWrap2.putInt((int) lrsVar2.a);
                                        byteBufferWrap2.putInt((int) lrsVar2.b);
                                    }
                                    map2.put(str6, new lrq(10, length3, byteBufferWrap2.array()));
                                    break;
                            }
                            i5 = i4;
                        } else {
                            int i15 = lrrVar.d;
                            if (i15 == -1 || !(i15 == ((Integer) pairL.first).intValue() || i15 == ((Integer) pairL.second).intValue())) {
                                if (i6 != 1 && i6 != 7) {
                                    if (i6 != 2) {
                                        if (a) {
                                            StringBuilder sb = new StringBuilder("Given tag (");
                                            sb.append(str6);
                                            sb.append(") value didn't match with one of expected formats: ");
                                            String[] strArr = i;
                                            sb.append(strArr[i6]);
                                            sb.append(i15 == -1 ? "" : ", ".concat(String.valueOf(strArr[i15])));
                                            sb.append(" (guess: ");
                                            sb.append(strArr[((Integer) pairL.first).intValue()]);
                                            sb.append(((Integer) pairL.second).intValue() != -1 ? ", ".concat(String.valueOf(strArr[((Integer) pairL.second).intValue()])) : "");
                                            sb.append(")");
                                            Log.d(str7, sb.toString());
                                        }
                                    }
                                }
                                switch (i6) {
                                }
                                i5 = i4;
                            } else {
                                i6 = i15;
                            }
                            switch (i6) {
                            }
                            i5 = i4;
                        }
                    }
                    i2 = i3;
                    i5 = i4;
                }
            } else if (this.t) {
                i4 = 4;
                lrrVar = (lrr) ad[i4].get(str6);
                if (lrrVar == null) {
                }
            } else {
                i2 = i3;
            }
            i4 = i5 + 1;
            i3 = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(lrp lrpVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.y = lrpVar.a.size() + d(new lrp(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        lrpVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        lrpVar.b((int) crc32.getValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(lrp lrpVar) throws IOException {
        lrpVar.b(this.z.d.length + 22);
        CRC32 crc32 = new CRC32();
        lrpVar.b(1767135348);
        D(crc32, 1767135348);
        byte[] bArr = f;
        lrpVar.write(bArr);
        crc32.update(bArr);
        lrpVar.write(this.z.d);
        crc32.update(this.z.d);
        lrpVar.b((int) crc32.getValue());
        this.A = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] j() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Exception e2;
        InputStream inputStream = null;
        if (!this.t) {
            return null;
        }
        byte[] bArr = this.w;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.aj;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                        lrv.b(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception e3) {
                    e2 = e3;
                    fileDescriptor = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e2);
                    lrv.b(fileInputStream);
                    if (fileDescriptor != null) {
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileDescriptor = null;
                    inputStream = fileInputStream;
                    lrv.b(inputStream);
                    if (fileDescriptor != null) {
                    }
                    throw th;
                }
            } else {
                String str = this.q;
                if (str != null) {
                    fileInputStream = new FileInputStream(str);
                    fileDescriptor = null;
                } else {
                    FileDescriptor fileDescriptorDup = Os.dup(this.r);
                    try {
                        Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                        fileDescriptor = fileDescriptorDup;
                        fileInputStream = new FileInputStream(fileDescriptorDup);
                    } catch (Exception e4) {
                        e2 = e4;
                        fileDescriptor = fileDescriptorDup;
                        fileInputStream = null;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e2);
                        lrv.b(fileInputStream);
                        if (fileDescriptor != null) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileDescriptor = fileDescriptorDup;
                        lrv.b(inputStream);
                        if (fileDescriptor != null) {
                        }
                        throw th;
                    }
                }
            }
            try {
                try {
                    lro lroVar = new lro(fileInputStream);
                    lroVar.b(this.an + this.y);
                    byte[] bArr2 = new byte[this.ao];
                    lroVar.readFully(bArr2);
                    this.w = bArr2;
                    lrv.b(fileInputStream);
                    if (fileDescriptor != null) {
                        lrv.a(fileDescriptor);
                    }
                    return bArr2;
                } catch (Exception e5) {
                    e2 = e5;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e2);
                    lrv.b(fileInputStream);
                    if (fileDescriptor != null) {
                        lrv.a(fileDescriptor);
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = fileInputStream;
                lrv.b(inputStream);
                if (fileDescriptor != null) {
                    lrv.a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e6) {
            fileInputStream = null;
            e2 = e6;
            fileDescriptor = null;
        } catch (Throwable th4) {
            th = th4;
            fileDescriptor = null;
        }
    }

    public lru(String str) throws Throwable {
        FileInputStream fileInputStream;
        int length = l.length;
        this.ak = new HashMap[10];
        this.al = new HashSet(10);
        this.am = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            FileInputStream fileInputStream2 = null;
            this.aj = null;
            this.q = str;
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (G(fileInputStream.getFD())) {
                    this.r = fileInputStream.getFD();
                } else {
                    this.r = null;
                }
                u(fileInputStream);
                lrv.b(fileInputStream);
                return;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                lrv.b(fileInputStream2);
                throw th;
            }
        }
        throw new NullPointerException("filename cannot be null");
    }
}
