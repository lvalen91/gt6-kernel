package com.opensource.svgaplayer;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.utils.log.LogUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: SVGAParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u0003012B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u001a\u0010\u0018\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J*\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ \u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!H\u0002J\u000e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0003J\u001a\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u001a\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000eH\u0002J,\u0010,\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007J\u001a\u0010,\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u001a\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0012\u0010.\u001a\u0004\u0018\u00010!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010/\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/opensource/svgaplayer/SVGAParser;", "", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fileDownloader", "Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "getFileDownloader", "()Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "setFileDownloader", "(Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;)V", "buildCacheDir", "Ljava/io/File;", "cacheKey", "", "buildCacheKey", "url", "Ljava/net/URL;", "str", "decodeFromAssets", "", "name", "callback", "Lcom/opensource/svgaplayer/SVGAParser$ParseCompletion;", "decodeFromCacheKey", "decodeFromInputStream", "inputStream", "Ljava/io/InputStream;", "closeInputStream", "", "decodeFromURL", "Lkotlin/Function0;", "inflate", "", "byteArray", "init", "context", "invokeCompleteCallback", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "invokeErrorCallback", "e", "Ljava/lang/Exception;", "isCached", "parse", "assetsName", "readAsBytes", "unzip", "Companion", "FileDownloader", "ParseCompletion", "library_release"}, k = 1, mv = {1, 1, 13})
public final class SVGAParser {
    public static final String TAG = "SVGAParser";
    private FileDownloader fileDownloader = new FileDownloader();
    private Context mContext;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static ExecutorService threadPoolExecutor = Executors.newCachedThreadPool();
    private static SVGAParser mShareParser = new SVGAParser(null);

    /* JADX INFO: compiled from: SVGAParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/opensource/svgaplayer/SVGAParser$ParseCompletion;", "", "onComplete", "", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "onError", "library_release"}, k = 1, mv = {1, 1, 13})
    public interface ParseCompletion {
        void onComplete(SVGAVideoEntity videoItem);

        void onError();
    }

    public SVGAParser(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J`\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\u000b2%\u0010\u0010\u001a!\u0012\u0017\u0012\u00150\u0011j\u0002`\u0012¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00070\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "", "()V", "noCache", "", "resume", "Lkotlin/Function0;", "", "url", "Ljava/net/URL;", "complete", "Lkotlin/Function1;", "Ljava/io/InputStream;", "Lkotlin/ParameterName;", "name", "inputStream", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "library_release"}, k = 1, mv = {1, 1, 13})
    public static class FileDownloader {
        private boolean noCache;

        public Function0<Unit> resume(final URL url, final Function1<? super InputStream, Unit> complete, final Function1<? super Exception, Unit> failure) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(complete, "complete");
            Intrinsics.checkParameterIsNotNull(failure, "failure");
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.opensource.svgaplayer.SVGAParser$FileDownloader$resume$cancelBlock$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    booleanRef.element = true;
                }
            };
            SVGAParser.INSTANCE.getThreadPoolExecutor$library_release().execute(new Runnable() { // from class: com.opensource.svgaplayer.SVGAParser$FileDownloader$resume$1
                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    try {
                        LogUtils.INSTANCE.info(SVGAParser.TAG, "svga file download start ================");
                        if (HttpResponseCache.getInstalled() == null && !this.this$0.noCache) {
                            LogUtils.INSTANCE.error(SVGAParser.TAG, "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                            LogUtils.INSTANCE.error(SVGAParser.TAG, "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
                        }
                        URLConnection uRLConnectionOpenConnection = url.openConnection();
                        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                            uRLConnectionOpenConnection = null;
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                        if (httpURLConnection != null) {
                            httpURLConnection.setConnectTimeout(20000);
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.connect();
                            InputStream inputStream = httpURLConnection.getInputStream();
                            Throwable th = (Throwable) null;
                            try {
                                InputStream inputStream2 = inputStream;
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                Throwable th2 = (Throwable) null;
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                                    byte[] bArr = new byte[4096];
                                    while (!booleanRef.element && (i = inputStream2.read(bArr, 0, 4096)) != -1) {
                                        byteArrayOutputStream2.write(bArr, 0, i);
                                    }
                                    if (booleanRef.element) {
                                        CloseableKt.closeFinally(byteArrayOutputStream, th2);
                                        CloseableKt.closeFinally(inputStream, th);
                                        return;
                                    }
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
                                    Throwable th3 = (Throwable) null;
                                    try {
                                        LogUtils.INSTANCE.info(SVGAParser.TAG, "svga file download end");
                                        complete.invoke(byteArrayInputStream);
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(byteArrayInputStream, th3);
                                        Unit unit2 = Unit.INSTANCE;
                                        CloseableKt.closeFinally(byteArrayOutputStream, th2);
                                        Unit unit3 = Unit.INSTANCE;
                                        CloseableKt.closeFinally(inputStream, th);
                                        return;
                                    } catch (Throwable th4) {
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            CloseableKt.closeFinally(byteArrayInputStream, th4);
                                            throw th5;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        CloseableKt.closeFinally(byteArrayOutputStream, th6);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                throw th8;
                            }
                            try {
                                throw th8;
                            } catch (Throwable th9) {
                                CloseableKt.closeFinally(inputStream, th8);
                                throw th9;
                            }
                        }
                    } catch (Exception e) {
                        LogUtils.INSTANCE.info(SVGAParser.TAG, "svga file download fail");
                        e.printStackTrace();
                        failure.invoke(e);
                    }
                }
            });
            return function0;
        }
    }

    public final FileDownloader getFileDownloader() {
        return this.fileDownloader;
    }

    public final void setFileDownloader(FileDownloader fileDownloader) {
        Intrinsics.checkParameterIsNotNull(fileDownloader, "<set-?>");
        this.fileDownloader = fileDownloader;
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/opensource/svgaplayer/SVGAParser$Companion;", "", "()V", "TAG", "", "mShareParser", "Lcom/opensource/svgaplayer/SVGAParser;", "threadPoolExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getThreadPoolExecutor$library_release", "()Ljava/util/concurrent/ExecutorService;", "setThreadPoolExecutor$library_release", "(Ljava/util/concurrent/ExecutorService;)V", "setThreadPoolExecutor", "", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "shareParser", "library_release"}, k = 1, mv = {1, 1, 13})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExecutorService getThreadPoolExecutor$library_release() {
            return SVGAParser.threadPoolExecutor;
        }

        public final void setThreadPoolExecutor$library_release(ExecutorService executorService) {
            SVGAParser.threadPoolExecutor = executorService;
        }

        public final void setThreadPoolExecutor(ThreadPoolExecutor executor) {
            Intrinsics.checkParameterIsNotNull(executor, "executor");
            setThreadPoolExecutor$library_release(executor);
        }

        public final SVGAParser shareParser() {
            return SVGAParser.mShareParser;
        }
    }

    public final void init(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.mContext = context;
    }

    public final void decodeFromAssets(String name, ParseCompletion callback) {
        AssetManager assets;
        InputStream inputStreamOpen;
        Intrinsics.checkParameterIsNotNull(name, "name");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        try {
            LogUtils.INSTANCE.info(TAG, "================ decode from assets ================");
            Context context = this.mContext;
            if (context == null || (assets = context.getAssets()) == null || (inputStreamOpen = assets.open(name)) == null) {
                return;
            }
            LogUtils.INSTANCE.info(TAG, "decode from assets ---> input stream");
            decodeFromInputStream(inputStreamOpen, buildCacheKey("file:///assets/" + name), callback, true);
        } catch (Exception e) {
            invokeErrorCallback(e, callback);
        }
    }

    public final Function0<Unit> decodeFromURL(final URL url, final ParseCompletion callback) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        LogUtils.INSTANCE.info(TAG, "================ decode from url ================");
        if (isCached(buildCacheKey(url))) {
            LogUtils.INSTANCE.info(TAG, "we find cached");
            threadPoolExecutor.execute(new Runnable() { // from class: com.opensource.svgaplayer.SVGAParser.decodeFromURL.1
                @Override // java.lang.Runnable
                public final void run() {
                    LogUtils.INSTANCE.info(SVGAParser.TAG, "decode from url ----> cachedKey");
                    SVGAParser sVGAParser = SVGAParser.this;
                    sVGAParser.decodeFromCacheKey(sVGAParser.buildCacheKey(url), callback);
                }
            });
            return null;
        }
        LogUtils.INSTANCE.info(TAG, "we have no cached, prepare start download");
        return this.fileDownloader.resume(url, new Function1<InputStream, Unit>() { // from class: com.opensource.svgaplayer.SVGAParser.decodeFromURL.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InputStream inputStream) {
                invoke2(inputStream);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InputStream it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                LogUtils.INSTANCE.info(SVGAParser.TAG, "decode from url ----> input stream");
                SVGAParser sVGAParser = SVGAParser.this;
                SVGAParser.decodeFromInputStream$default(sVGAParser, it, sVGAParser.buildCacheKey(url), callback, false, 8, null);
            }
        }, new Function1<Exception, Unit>() { // from class: com.opensource.svgaplayer.SVGAParser.decodeFromURL.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                invoke2(exc);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Exception it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                SVGAParser.this.invokeErrorCallback(it, callback);
            }
        });
    }

    public static /* synthetic */ void decodeFromInputStream$default(SVGAParser sVGAParser, InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.decodeFromInputStream(inputStream, str, parseCompletion, z);
    }

    public final void decodeFromInputStream(InputStream inputStream, String cacheKey, ParseCompletion callback, boolean closeInputStream) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(cacheKey, "cacheKey");
        threadPoolExecutor.execute(new AnonymousClass1(inputStream, cacheKey, callback, closeInputStream));
    }

    /* JADX INFO: renamed from: com.opensource.svgaplayer.SVGAParser$decodeFromInputStream$1, reason: invalid class name */
    /* JADX INFO: compiled from: SVGAParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 13})
    static final class AnonymousClass1 implements Runnable {
        final /* synthetic */ String $cacheKey;
        final /* synthetic */ ParseCompletion $callback;
        final /* synthetic */ boolean $closeInputStream;
        final /* synthetic */ InputStream $inputStream;

        AnonymousClass1(InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z) {
            this.$inputStream = inputStream;
            this.$cacheKey = str;
            this.$callback = parseCompletion;
            this.$closeInputStream = z;
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            try {
                try {
                    LogUtils.INSTANCE.info(SVGAParser.TAG, "decode from input stream, read as bytes ================");
                    byte[] asBytes = SVGAParser.this.readAsBytes(this.$inputStream);
                    if (asBytes != null) {
                        if (asBytes.length > 4 && asBytes[0] == 80 && asBytes[1] == 75 && asBytes[2] == 3 && asBytes[3] == 4) {
                            if (!SVGAParser.this.buildCacheDir(this.$cacheKey).exists() || SVGAParserKt.isUnzipping) {
                                synchronized (Integer.valueOf(SVGAParserKt.fileLock)) {
                                    if (!SVGAParser.this.buildCacheDir(this.$cacheKey).exists()) {
                                        SVGAParserKt.isUnzipping = true;
                                        LogUtils.INSTANCE.info(SVGAParser.TAG, "we have no cached, unzip start");
                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(asBytes);
                                        Throwable th = (Throwable) null;
                                        try {
                                            SVGAParser.this.unzip(byteArrayInputStream, this.$cacheKey);
                                            SVGAParserKt.isUnzipping = false;
                                            Unit unit = Unit.INSTANCE;
                                            CloseableKt.closeFinally(byteArrayInputStream, th);
                                        } catch (Throwable th2) {
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                CloseableKt.closeFinally(byteArrayInputStream, th2);
                                                throw th3;
                                            }
                                        }
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                            LogUtils.INSTANCE.info(SVGAParser.TAG, "decode from input stream ----> cache key ：" + this.$cacheKey);
                            SVGAParser.this.decodeFromCacheKey(this.$cacheKey, this.$callback);
                        } else {
                            LogUtils.INSTANCE.info(SVGAParser.TAG, "decode from input stream, inflate start");
                            byte[] bArrInflate = SVGAParser.this.inflate(asBytes);
                            if (bArrInflate != null) {
                                MovieEntity movieEntityDecode = MovieEntity.ADAPTER.decode(bArrInflate);
                                Intrinsics.checkExpressionValueIsNotNull(movieEntityDecode, "MovieEntity.ADAPTER.decode(it)");
                                final SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(movieEntityDecode, new File(this.$cacheKey));
                                sVGAVideoEntity.prepare$library_release(new Function0<Unit>() { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        LogUtils.INSTANCE.info(SVGAParser.TAG, "decode from input stream, inflate end");
                                        SVGAParser.this.invokeCompleteCallback(sVGAVideoEntity, this.$callback);
                                    }
                                });
                            } else {
                                LogUtils.INSTANCE.error(SVGAParser.TAG, "inflate(bytes) cause exception");
                            }
                        }
                    } else {
                        LogUtils.INSTANCE.error(SVGAParser.TAG, "readAsBytes(inputStream) cause exception");
                    }
                    if (!this.$closeInputStream) {
                        return;
                    }
                } catch (Exception e) {
                    SVGAParser.this.invokeErrorCallback(e, this.$callback);
                    if (!this.$closeInputStream) {
                        return;
                    }
                }
                this.$inputStream.close();
            } catch (Throwable th4) {
                if (this.$closeInputStream) {
                    this.$inputStream.close();
                }
                throw th4;
            }
        }
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromAssets(assetsName, callback)", imports = {}))
    public final void parse(String assetsName, ParseCompletion callback) {
        Intrinsics.checkParameterIsNotNull(assetsName, "assetsName");
        decodeFromAssets(assetsName, callback);
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromURL(url, callback)", imports = {}))
    public final void parse(URL url, ParseCompletion callback) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        decodeFromURL(url, callback);
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)", imports = {}))
    public static /* synthetic */ void parse$default(SVGAParser sVGAParser, InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.parse(inputStream, str, parseCompletion, z);
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)", imports = {}))
    public final void parse(InputStream inputStream, String cacheKey, ParseCompletion callback, boolean closeInputStream) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(cacheKey, "cacheKey");
        decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeCompleteCallback(final SVGAVideoEntity videoItem, final ParseCompletion callback) {
        LogUtils.INSTANCE.info(TAG, "invokeCompleteCallback called");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        Context context = this.mContext;
        new Handler(context != null ? context.getMainLooper() : null).post(new Runnable() { // from class: com.opensource.svgaplayer.SVGAParser.invokeCompleteCallback.1
            @Override // java.lang.Runnable
            public final void run() {
                ParseCompletion parseCompletion = callback;
                if (parseCompletion != null) {
                    parseCompletion.onComplete(videoItem);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeErrorCallback(Exception e, final ParseCompletion callback) {
        LogUtils.INSTANCE.error(TAG, "invokeErrorCallback called", e);
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        Context context = this.mContext;
        new Handler(context != null ? context.getMainLooper() : null).post(new Runnable() { // from class: com.opensource.svgaplayer.SVGAParser.invokeErrorCallback.1
            @Override // java.lang.Runnable
            public final void run() {
                ParseCompletion parseCompletion = callback;
                if (parseCompletion != null) {
                    parseCompletion.onError();
                }
            }
        });
    }

    private final boolean isCached(String cacheKey) {
        return buildCacheDir(cacheKey).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void decodeFromCacheKey(String cacheKey, ParseCompletion callback) {
        File cacheDir;
        LogUtils.INSTANCE.debug(TAG, "decodeFromCacheKey called with cacheKey : " + cacheKey);
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        try {
            LogUtils.INSTANCE.info(TAG, "decode from cache key ================");
            StringBuilder sb = new StringBuilder();
            Context context = this.mContext;
            File file = new File(sb.append((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath()).append("/").append(cacheKey).append("/").toString());
            File file2 = new File(file, "movie.binary");
            File file3 = file2.isFile() ? file2 : null;
            File file4 = new File(file, "movie.spec");
            File file5 = file4.isFile() ? file4 : null;
            if (file3 != null) {
                LogUtils.INSTANCE.info(TAG, "parse from binary file");
                try {
                    LogUtils.INSTANCE.info(TAG, "binary change to entity");
                    FileInputStream fileInputStream = new FileInputStream(file3);
                    Throwable th = (Throwable) null;
                    try {
                        LogUtils.INSTANCE.info(TAG, "binary change to entity success");
                        MovieEntity movieEntityDecode = MovieEntity.ADAPTER.decode(fileInputStream);
                        Intrinsics.checkExpressionValueIsNotNull(movieEntityDecode, "MovieEntity.ADAPTER.decode(it)");
                        invokeCompleteCallback(new SVGAVideoEntity(movieEntityDecode, file), callback);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileInputStream, th);
                        return;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e) {
                    LogUtils.INSTANCE.error(TAG, "binary change to entity fail", e);
                    file.delete();
                    file3.delete();
                    throw e;
                }
            }
            if (file5 != null) {
                LogUtils.INSTANCE.info(TAG, "parse from spec file");
                try {
                    LogUtils.INSTANCE.info(TAG, "spec change to entity");
                    FileInputStream fileInputStream2 = new FileInputStream(file5);
                    Throwable th4 = (Throwable) null;
                    try {
                        FileInputStream fileInputStream3 = fileInputStream2;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Throwable th5 = (Throwable) null;
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                            int i = 2048;
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i2 = fileInputStream3.read(bArr, 0, i);
                                if (i2 != -1) {
                                    byteArrayOutputStream2.write(bArr, 0, i2);
                                    i = 2048;
                                } else {
                                    JSONObject jSONObject = new JSONObject(byteArrayOutputStream2.toString());
                                    LogUtils.INSTANCE.info(TAG, "spec change to entity success");
                                    invokeCompleteCallback(new SVGAVideoEntity(jSONObject, file), callback);
                                    Unit unit2 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(byteArrayOutputStream, th5);
                                    Unit unit3 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(fileInputStream2, th4);
                                    return;
                                }
                                try {
                                    throw th;
                                } catch (Throwable th6) {
                                    CloseableKt.closeFinally(fileInputStream2, th);
                                    throw th6;
                                }
                            }
                        } catch (Throwable th7) {
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                CloseableKt.closeFinally(byteArrayOutputStream, th7);
                                throw th8;
                            }
                        }
                    } catch (Throwable th9) {
                        throw th9;
                    }
                } catch (Exception e2) {
                    LogUtils.INSTANCE.error(TAG, "spec change to entity fail", e2);
                    file.delete();
                    file5.delete();
                    throw e2;
                }
            }
            LogUtils.INSTANCE.error(TAG, "decode " + cacheKey + " from cacheKey binaryFile and specJsonFile is null");
            invokeErrorCallback(new FileNotFoundException(' ' + cacheKey + " binary or spec not found"), callback);
            return;
        } catch (Exception e3) {
            LogUtils.INSTANCE.error(TAG, "decode from cacheKey :" + cacheKey + "  fail");
            LogUtils.INSTANCE.error(TAG, e3);
            invokeErrorCallback(e3, callback);
        }
        LogUtils.INSTANCE.error(TAG, "decode from cacheKey :" + cacheKey + "  fail");
        LogUtils.INSTANCE.error(TAG, e3);
        invokeErrorCallback(e3, callback);
    }

    private final String buildCacheKey(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
        if (str == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes);
        String string = "";
        for (byte b : messageDigest.digest()) {
            StringBuilder sbAppend = new StringBuilder().append(string);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
            string = sbAppend.append(str2).toString();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildCacheKey(URL url) {
        String string = url.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "url.toString()");
        return buildCacheKey(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File buildCacheDir(String cacheKey) {
        File cacheDir;
        StringBuilder sb = new StringBuilder();
        Context context = this.mContext;
        return new File(sb.append((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath()).append("/").append(cacheKey).append("/").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] readAsBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = (Throwable) null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            byte[] bArr = new byte[2048];
            while (true) {
                int i = inputStream.read(bArr, 0, 2048);
                if (i > 0) {
                    byteArrayOutputStream2.write(bArr, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, th);
                    return byteArray;
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(byteArrayOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] inflate(byte[] byteArray) throws IOException {
        Inflater inflater = new Inflater();
        inflater.setInput(byteArray, 0, byteArray.length);
        byte[] bArr = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = (Throwable) null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            while (true) {
                int iInflate = inflater.inflate(bArr, 0, 2048);
                if (iInflate > 0) {
                    byteArrayOutputStream2.write(bArr, 0, iInflate);
                } else {
                    inflater.end();
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, th);
                    return byteArray2;
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(byteArrayOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unzip(InputStream inputStream, String cacheKey) throws Exception {
        LogUtils.INSTANCE.info(TAG, "unzip prepare ================");
        LogUtils.INSTANCE.info(TAG, "unzip start");
        File fileBuildCacheDir = buildCacheDir(cacheKey);
        fileBuildCacheDir.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            Throwable th = (Throwable) null;
            try {
                ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
                Throwable th2 = (Throwable) null;
                try {
                    ZipInputStream zipInputStream2 = zipInputStream;
                    while (true) {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry != null) {
                            String name = nextEntry.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, "zipItem.name");
                            if (!StringsKt.contains$default((CharSequence) name, (CharSequence) "/", false, 2, (Object) null)) {
                                FileOutputStream fileOutputStream = new FileOutputStream(new File(fileBuildCacheDir, nextEntry.getName()));
                                Throwable th3 = (Throwable) null;
                                try {
                                    FileOutputStream fileOutputStream2 = fileOutputStream;
                                    byte[] bArr = new byte[2048];
                                    while (true) {
                                        int i = zipInputStream2.read(bArr);
                                        if (i <= 0) {
                                            break;
                                        } else {
                                            fileOutputStream2.write(bArr, 0, i);
                                        }
                                    }
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(fileOutputStream, th3);
                                    LogUtils.INSTANCE.info(TAG, "unzip end");
                                    zipInputStream2.closeEntry();
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        CloseableKt.closeFinally(fileOutputStream, th4);
                                        throw th5;
                                    }
                                }
                            }
                        } else {
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(zipInputStream, th2);
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(bufferedInputStream, th);
                            return;
                        }
                        try {
                            throw th;
                        } catch (Throwable th6) {
                            CloseableKt.closeFinally(bufferedInputStream, th);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        CloseableKt.closeFinally(zipInputStream, th7);
                        throw th8;
                    }
                }
            } catch (Throwable th9) {
                throw th9;
            }
        } catch (Exception e) {
            Exception exc = e;
            LogUtils.INSTANCE.error(TAG, "unzip error", exc);
            fileBuildCacheDir.delete();
            throw exc;
        }
    }
}
