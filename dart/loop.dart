void main() {
  final start = DateTime.now().microsecondsSinceEpoch;

  for (var i = 1; i <= 100000; i++) {
    // loop body
  }

  final end = DateTime.now().microsecondsSinceEpoch;
  final elapsed = end - start;

  print('Dart loop took: $elapsed µs');
}