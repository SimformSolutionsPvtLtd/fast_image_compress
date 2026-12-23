import 'package:fast_image_compress_example/main.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  testWidgets('Shows the pick and compress buttons', (tester) async {
    await tester.pumpWidget(const MyApp());

    expect(find.text('Pick Image'), findsOneWidget);
    expect(find.text('Compress Image'), findsOneWidget);
  });
}
